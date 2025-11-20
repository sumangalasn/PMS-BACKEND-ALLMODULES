import React, { useEffect, useState } from "react";
import axios from "axios";

const PAGE_SIZE = 10;

const AdminTasks = () => {
  const [tasks, setTasks] = useState([]);
  const [projects, setProjects] = useState([]);

  const [startDate, setStartDate] = useState("");
  const [endDate, setEndDate] = useState("");
  const [projectId, setProjectId] = useState("");
  const [hideCompleted, setHideCompleted] = useState(false);
  const [search, setSearch] = useState("");

  const [page, setPage] = useState(0);
  const [totalPages, setTotalPages] = useState(1);

  const token = localStorage.getItem("token");

  const axiosInstance = axios.create({
    baseURL: "http://localhost:8085",
    headers: { Authorization: `Bearer ${token}` },
  });

  const fetchTasks = () => {
    axiosInstance
      .get("/api/admin/tasks", {
        params: {
          page,
          size: PAGE_SIZE,
          search: search || undefined,
          startDate: startDate || undefined,
          endDate: endDate || undefined,
          projectId: projectId || undefined,
          hideCompleted,
        },
      })
      .then((res) => {
        setTasks(res.data.content || res.data);
        setTotalPages(res.data.totalPages || 1);
      });
  };

  useEffect(() => {
    axiosInstance.get("/api/admin/projects").then((res) => {
      setProjects(res.data);
    });
  }, [axiosInstance]);

  useEffect(() => {
    fetchTasks();
  }, [page]);

  const handleApply = () => {
    setPage(0);
    fetchTasks();
  };

  const getStatusBadge = (status) => {
    if (!status) return "badge bg-secondary";

    return status.toLowerCase() === "completed"
      ? "badge bg-success"
      : "badge bg-danger";
  };

  return (
    <>
      {/* ======================== SCREENSHOT EXACT CSS ======================== */}
      <style>{`
        body {
          background: #eef2f8;
        }

        .page-container {
          padding: 25px 40px;
        }

        .section-card {
          background: #fff;
          padding: 25px;
          border-radius: 8px;
          box-shadow: 0 2px 6px rgba(0,0,0,0.06);
          margin-bottom: 30px;
        }

        h4 {
          font-size: 24px;
          font-weight: 600;
          color: #333;
        }

        /* Filter Section */
        .filter-title {
          font-size: 20px;
          font-weight: 600;
          margin-bottom: 20px;
        }

        .filter-row label {
          font-size: 13px;
          font-weight: 600;
          color: #444;
        }

        .form-control,
        .form-select {
          border-radius: 4px;
          height: 40px;
          font-size: 14px;
        }

        .btn-apply {
          background: #27ae60;
          color: white;
          padding: 8px 22px;
          font-weight: 600;
          border-radius: 4px;
        }

        /* Divider between sections */
        .divider {
          width: 100%;
          height: 2px;
          background: #e5e9f0;
          margin: 20px 0;
        }

        /* Tasks Header */
        .tasks-header {
          display: flex;
          justify-content: space-between;
          align-items: center;
        }

        .add-task-btn {
          background: #2ecc71;
          color: white;
          font-size: 13px;
          padding: 6px 16px;
          font-weight: 600;
          border-radius: 4px;
          border: none;
        }

        /* Table Styling */
        table thead {
          background: #f9fbfc;
          border-bottom: 1px solid #e0e6ef;
        }

        table thead th {
          font-size: 13px;
          font-weight: 600;
          color: #555;
        }

        table tbody td {
          vertical-align: middle;
          font-size: 14px;
        }

        /* Action Buttons */
        .action-btn {
          width: 28px;
          height: 28px;
          border-radius: 50%;
          display: inline-flex;
          align-items: center;
          justify-content: center;
          color: white;
          margin-right: 6px;
          cursor: pointer;
        }

        .edit-btn {
          background: #3498db;
        }

        .delete-btn {
          background: #e74c3c;
        }

        /* Pagination */
        .pagination-area {
          display: flex;
          justify-content: space-between;
          align-items: center;
          margin-top: 10px;
        }

        .pagination-btn {
          padding: 5px 12px;
          border: 1px solid #d1d5db;
          background: #fff;
          border-radius: 4px;
          margin: 0 2px;
        }

        .pagination-btn.active {
          background: #3498db;
          color: #fff;
          border-color: #3498db;
        }
      `}</style>

      {/* ======================== PAGE WRAPPER ======================== */}
      <div className="container-fluid page-container">

        {/* FILTER CARD */}
        <div className="section-card">
          <div className="filter-title">Filter Results</div>

          <div className="row filter-row">

            <div className="col-md-4">
              <label>Select Due Date Range</label>
              <div className="d-flex gap-2">
                <input
                  type="date"
                  className="form-control"
                  value={startDate}
                  onChange={(e) => setStartDate(e.target.value)}
                />
                <span className="mt-2">to</span>
                <input
                  type="date"
                  className="form-control"
                  value={endDate}
                  onChange={(e) => setEndDate(e.target.value)}
                />
              </div>
            </div>

            <div className="col-md-3">
              <label>Select Project</label>
              <select
                className="form-select"
                value={projectId}
                onChange={(e) => setProjectId(e.target.value)}
              >
                <option value="">Choose Project</option>
                {projects.map((p) => (
                  <option key={p.id} value={p.id}>
                    {p.name}
                  </option>
                ))}
              </select>
            </div>

            <div className="col-md-3 d-flex mt-4">
              <input
                type="checkbox"
                checked={hideCompleted}
                onChange={(e) => setHideCompleted(e.target.checked)}
              />
              <label className="ms-2 mt-1">Hide Completed Tasks</label>
            </div>

            <div className="col-md-2 d-flex align-items-end">
              <button className="btn btn-apply w-100" onClick={handleApply}>
                Apply
              </button>
            </div>

          </div>
        </div>

        {/* SECTION DIVIDER */}
        <div className="divider"></div>

        {/* TASKS SECTION */}
        <div className="section-card">

          <div className="tasks-header mb-3">
            <h5>Tasks</h5>
            <button className="add-task-btn">Add New Task +</button>
          </div>

          {/* Search Bar */}
          <div className="d-flex justify-content-end mb-2">
            <span className="me-2">Search:</span>
            <input
              type="text"
              className="form-control form-control-sm"
              style={{ width: 160 }}
              value={search}
              onChange={(e) => setSearch(e.target.value)}
              onKeyDown={(e) => e.key === "Enter" && handleApply()}
            />
          </div>

          {/* TABLE */}
          <table className="table table-bordered">
            <thead>
              <tr>
                <th>Id</th>
                <th>Project</th>
                <th>Task</th>
                <th>Assignee</th>
                <th>Due Date</th>
                <th>Status</th>
                <th>Action</th>
              </tr>
            </thead>

            <tbody>
              {tasks.length === 0 && (
                <tr>
                  <td colSpan="7" className="text-center">No tasks found</td>
                </tr>
              )}

              {tasks.map((task, index) => (
                <tr key={index}>
                  <td>{index + 1}</td>
                  <td>{task.projectName}</td>
                  <td>{task.taskName || task.title}</td>
                  <td>{task.assignee}</td>
                  <td>
                    {new Date(task.dueDate).toLocaleDateString("en-GB", {
                      day: "2-digit",
                      month: "short",
                      year: "2-digit",
                    })}
                  </td>
                  <td>
                    <span className={getStatusBadge(task.status)}>
                      {task.status}
                    </span>
                  </td>
                  <td>
                    <span className="action-btn edit-btn">✎</span>
                    <span className="action-btn delete-btn">✕</span>
                  </td>
                </tr>
              ))}
            </tbody>
          </table>

          {/* PAGINATION */}
          <div className="pagination-area">
            <small>Showing {tasks.length} entries</small>

            <div>
              <button
                className="pagination-btn"
                disabled={page === 0}
                onClick={() => setPage(page - 1)}
              >
                Previous
              </button>

              <button className="pagination-btn active">{page + 1}</button>

              <button
                className="pagination-btn"
                disabled={page + 1 >= totalPages}
                onClick={() => setPage(page + 1)}
              >
                Next
              </button>
            </div>
          </div>

        </div>

      </div>
    </>
  );
};

export default AdminTasks;
