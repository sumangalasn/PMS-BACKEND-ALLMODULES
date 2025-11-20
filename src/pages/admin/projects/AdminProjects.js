import React, { useEffect, useState } from "react";
import Swal from "sweetalert2";
import adminService from "../../../services/adminService";

export default function AdminProjects() {
  const [projects, setProjects] = useState([]);
  const [search, setSearch] = useState("");
  const [page, setPage] = useState(1);

  const [showCreate, setShowCreate] = useState(false);
  const [showEdit, setShowEdit] = useState(false);
  const [showCategory, setShowCategory] = useState(false);

  const [editData, setEditData] = useState(null);

  const pageSize = 10;

  /* LOAD PROJECTS */
  async function loadProjects() {
    try {
      const res = await adminService.getProjects();
      console.log("PROJECT API:", res.data);
      setProjects(res.data || []);
    } catch (err) {
      console.error("Error loading projects", err);
    }
  }

  useEffect(() => {
    injectStyles();
    loadProjects();
  }, []);

  /* FILTER */
  const filtered = projects.filter((p) =>
    (p.projectName || "").toLowerCase().includes(search.toLowerCase())
  );

  /* PAGINATION */
  const paginated = filtered.slice((page - 1) * pageSize, page * pageSize);
  const totalPages = Math.ceil(filtered.length / pageSize);

  /* DELETE PROJECT */
  const deleteProject = async (id) => {
    Swal.fire({
      title: "Are you sure?",
      text: "Do you want to delete this project?",
      icon: "warning",
      showCancelButton: true,
      confirmButtonColor: "#d33",
      cancelButtonColor: "#3085d6",
      confirmButtonText: "Yes, delete",
    }).then(async (result) => {
      if (result.isConfirmed) {
        await adminService.deleteProject(id);
        Swal.fire("Deleted!", "Project removed.", "success");
        loadProjects();
      }
    });
  };

  /* CREATE PROJECT SUBMIT */
  const createProjectSubmit = async (e) => {
    e.preventDefault();
    const form = new FormData(e.target);

    const body = {
      projectName: form.get("projectName"),
      clientName: form.get("clientName"),
      deadline: form.get("deadline"),
      description: form.get("description"),
      completionPercentage: parseInt(form.get("completionPercentage")),
      status: form.get("status"),
      projectMembers: form
        .get("projectMembers")
        .split(",")
        .map((x) => x.trim()),
    };

    await adminService.addProject(body);
    Swal.fire("Success", "Project created successfully!", "success");
    setShowCreate(false);
    loadProjects();
  };

  /* EDIT PROJECT SUBMIT */
  const editProjectSubmit = async (e) => {
    e.preventDefault();
    const form = new FormData(e.target);

    const body = {
      projectName: form.get("projectName"),
      clientName: form.get("clientName"),
      deadline: form.get("deadline"),
      description: form.get("description"),
      completionPercentage: parseInt(form.get("completionPercentage")),
      status: form.get("status"),
      projectMembers: form
        .get("projectMembers")
        .split(",")
        .map((x) => x.trim()),
    };

    await adminService.updateProject(editData.id, body);
    Swal.fire("Updated", "Project updated successfully!", "success");

    setShowEdit(false);
    loadProjects();
  };

  return (
    <div className="projects-container">
      {/* CREATE PROJECT POPUP */}
      {showCreate && (
        <div className="popup-overlay">
          <form className="popup-box" onSubmit={createProjectSubmit}>
            <h3>Create Project</h3>

            <input name="projectName" placeholder="Project Name" required />
            <input name="clientName" placeholder="Client Name" required />
            <input name="deadline" type="date" required />
            <input
              name="projectMembers"
              placeholder="Members (comma-separated)"
            />
            <input
              name="completionPercentage"
              type="number"
              placeholder="Completion %"
              required
            />

            <select name="status">
              <option value="IN_PROGRESS">IN_PROGRESS</option>
              <option value="COMPLETED">COMPLETED</option>
              <option value="ON_HOLD">ON_HOLD</option>
            </select>

            <textarea name="description" placeholder="Description"></textarea>

            <div className="popup-actions">
              <button className="btn-save">Save</button>
              <button className="btn-cancel" onClick={() => setShowCreate(false)}>
                Cancel
              </button>
            </div>
          </form>
        </div>
      )}

      {/* EDIT POPUP */}
      {showEdit && editData && (
        <div className="popup-overlay">
          <form className="popup-box" onSubmit={editProjectSubmit}>
            <h3>Edit Project</h3>

            <input
              name="projectName"
              defaultValue={editData.projectName}
              required
            />
            <input
              name="clientName"
              defaultValue={editData.clientName}
              required
            />
            <input
              name="deadline"
              type="date"
              defaultValue={editData.deadline}
              required
            />
            <input
              name="projectMembers"
              defaultValue={editData.projectMembers?.join(", ")}
            />
            <input
              name="completionPercentage"
              type="number"
              defaultValue={editData.completionPercentage}
            />

            <select name="status" defaultValue={editData.status}>
              <option value="IN_PROGRESS">IN_PROGRESS</option>
              <option value="COMPLETED">COMPLETED</option>
              <option value="ON_HOLD">ON_HOLD</option>
            </select>

            <textarea
              name="description"
              defaultValue={editData.description}
            ></textarea>

            <div className="popup-actions">
              <button className="btn-save">Update</button>
              <button className="btn-cancel" onClick={() => setShowEdit(false)}>
                Cancel
              </button>
            </div>
          </form>
        </div>
      )}

      {/* CATEGORY POPUP */}
      {showCategory && (
        <div className="popup-overlay">
          <div className="popup-box">
            <h3>Create Project Category</h3>

            <input placeholder="Category Name" />

            <div className="popup-actions">
              <button className="btn-save">Save</button>
              <button className="btn-cancel" onClick={() => setShowCategory(false)}>
                Cancel
              </button>
            </div>
          </div>
        </div>
      )}

      {/* HEADER BUTTONS */}
      <div className="top-buttons">
        <button className="btn-primary" onClick={() => setShowCreate(true)}>
          Add New Project +
        </button>

        <button className="btn-secondary" onClick={() => setShowCategory(true)}>
          Add New Project Category +
        </button>
      </div>

      {/* SEARCH & ENTRIES */}
      <div className="table-controls">
        <div>
          Show{" "}
          <select onChange={() => setPage(1)}>
            <option>10</option>
            <option>25</option>
            <option>50</option>
          </select>{" "}
          entries
        </div>

        <input
          type="text"
          placeholder="Search:"
          className="search-box"
          value={search}
          onChange={(e) => {
            setSearch(e.target.value);
            setPage(1);
          }}
        />
      </div>

      {/* TABLE */}
      <table className="projects-table">
        <thead>
          <tr>
            <th>Id</th>
            <th>Project</th>
            <th>Members</th>
            <th>Deadline</th>
            <th>Client</th>
            <th>Completion</th>
            <th>Action</th>
          </tr>
        </thead>

        <tbody>
          {paginated.length === 0 ? (
            <tr>
              <td colSpan="7" className="no-data">
                No projects found.
              </td>
            </tr>
          ) : (
            paginated.map((p) => (
              <tr key={p.id}>
                <td>{p.id}</td>
                <td className="project-name">{p.projectName}</td>

                <td>
                  <div className="member-avatars">
                    {p.projectMembers?.map((name, i) => (
                      <div key={i} className="avatar-circle">
                        {name.charAt(0).toUpperCase()}
                      </div>
                    ))}
                  </div>
                </td>

                <td>{formatDate(p.deadline)}</td>

                <td>{p.clientName}</td>

                <td>
                  <div className="progress-box">
                    <span>{p.completionPercentage}%</span>
                    <div className="progress-bar">
                      <div
                        className="progress-fill"
                        style={{ width: `${p.completionPercentage}%` }}
                      ></div>
                    </div>
                  </div>
                </td>

                <td>
                  <button
                    className="btn-edit"
                    onClick={() => {
                      setEditData(p);
                      setShowEdit(true);
                    }}
                  >
                    ✏️
                  </button>

                  <button
                    className="btn-delete"
                    onClick={() => deleteProject(p.id)}
                  >
                    ❌
                  </button>
                </td>
              </tr>
            ))
          )}
        </tbody>
      </table>

      {/* PAGINATION */}
      {totalPages > 1 && (
        <div className="pagination">
          <button disabled={page === 1} onClick={() => setPage(page - 1)}>
            Previous
          </button>
          <span className="page-number">{page}</span>
          <button disabled={page === totalPages} onClick={() => setPage(page + 1)}>
            Next
          </button>
        </div>
      )}
    </div>
  );
}

/* FORMAT DATE */
function formatDate(dateString) {
  if (!dateString) return "";
  const d = new Date(dateString);
  return d.toLocaleDateString("en-US", {
    day: "2-digit",
    month: "short",
    year: "numeric",
  });
}

/* CSS INJECTOR */
function injectStyles() {
  if (document.getElementById("projects-css")) return;

  const css = `
    .projects-container {
      background: #f7f9fc;
      padding: 20px;
      border-radius: 8px;
    }

    .top-buttons {
      display: flex;
      gap: 10px;
      margin-bottom: 20px;
    }

    .btn-primary {
      background: #28a745;
      color: white;
      padding: 8px 14px;
      border-radius: 4px;
      border: none;
      cursor: pointer;
    }

    .btn-secondary {
      background: #6c63ff;
      color: white;
      padding: 8px 14px;
      border-radius: 4px;
      border: none;
      cursor: pointer;
    }

    .table-controls {
      display: flex;
      justify-content: space-between;
      margin-bottom: 10px;
    }

    .search-box {
      padding: 6px 10px;
      border: 1px solid #ccc;
      border-radius: 4px;
    }

    .projects-table {
      width: 100%;
      border-collapse: collapse;
      background: white;
    }

    .projects-table th,
    .projects-table td {
      padding: 12px;
      border-bottom: 1px solid #eee;
    }

    .project-name {
      color: #007bff;
      cursor: pointer;
    }

    .member-avatars {
      display: flex;
    }

    .avatar-circle {
      width: 32px;
      height: 32px;
      background: #6c63ff;
      color: white;
      display: flex;
      justify-content: center;
      align-items: center;
      border-radius: 50%;
      margin-right: -8px;
      font-size: 14px;
      font-weight: bold;
      border: 2px solid white;
    }

    .progress-box {
      width: 120px;
    }

    .progress-bar {
      height: 6px;
      background: #eee;
      border-radius: 4px;
      margin-top: 4px;
    }

    .progress-fill {
      height: 6px;
      background: #e74c3c;
      border-radius: 4px;
    }

    .btn-edit,
    .btn-delete {
      background: none;
      border: none;
      cursor: pointer;
      font-size: 18px;
      margin-right: 6px;
    }

    .popup-overlay {
      position: fixed;
      top: 0;
      left: 0;
      width: 100%;
      height: 100%;
      background: rgba(0,0,0,0.5);
      display: flex;
      align-items: center;
      justify-content: center;
    }

    .popup-box {
      background: white;
      padding: 20px;
      width: 430px;
      border-radius: 10px;
      display: flex;
      flex-direction: column;
      gap: 10px;
    }

    .popup-box input,
    .popup-box textarea,
    .popup-box select {
      padding: 8px;
      border: 1px solid #ccc;
      border-radius: 5px;
    }

    .popup-actions {
      display: flex;
      justify-content: flex-end;
      gap: 10px;
    }

    .btn-save {
      background: #28a745;
      color: white;
      padding: 8px 12px;
      border: none;
      border-radius: 4px;
      cursor: pointer;
    }

    .btn-cancel {
      background: #e74c3c;
      color: white;
      padding: 8px 12px;
      border: none;
      border-radius: 4px;
      cursor: pointer;
    }

    .page-number {
      background: #ff4d4f;
      color: white;
      padding: 4px 10px;
      border-radius: 4px;
      margin: 0 8px;
    }
  `;

  const style = document.createElement("style");
  style.id = "projects-css";
  style.innerHTML = css;
  document.head.appendChild(style);
}
