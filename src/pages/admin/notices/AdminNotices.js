import React, { useEffect, useState } from "react";
import { ToastContainer, toast } from "react-toastify";
import "react-toastify/dist/ReactToastify.css";
import adminService from "../../../services/adminService";

const PAGE_SIZE = 10;

const AdminNotices = () => {
  const [notices, setNotices] = useState([]);
  const [search, setSearch] = useState("");
  const [page, setPage] = useState(0);
  const [totalPages, setTotalPages] = useState(1);

  const [showCreateModal, setShowCreateModal] = useState(false);
  const [showEditModal, setShowEditModal] = useState(false);
  const [showDeleteModal, setShowDeleteModal] = useState(false);

  const [newNotice, setNewNotice] = useState({
    message: "",
  });

  const [editNotice, setEditNotice] = useState(null);
  const [noticeToDelete, setNoticeToDelete] = useState(null);

  // Load notices from API
  const fetchNotices = () => {
    adminService
      .getNotices()
      .then((res) => {
        setNotices(res.data);
      })
      .catch((err) => console.error("Error fetching notices:", err));
  };

  useEffect(() => {
    fetchNotices();
  }, []);

  // ===== CREATE NOTICE =====
  const handleCreateSubmit = (e) => {
    e.preventDefault();

    adminService
      .addNotice(newNotice)
      .then(() => {
        toast.success("Notice added successfully!");
        setShowCreateModal(false);
        setNewNotice({ message: "" });
        fetchNotices();
      })
      .catch(() => toast.error("Failed to add notice"));
  };

  // ===== EDIT NOTICE =====
  const handleEditSubmit = (e) => {
    e.preventDefault();
    adminService
      .updateNotice(editNotice.id, editNotice)
      .then(() => {
        toast.success("Notice updated successfully!");
        setShowEditModal(false);
        setEditNotice(null);
        fetchNotices();
      })
      .catch(() => toast.error("Failed to update notice"));
  };

  // ===== DELETE NOTICE =====
  const handleConfirmDelete = () => {
    adminService
      .deleteNotice(noticeToDelete.id)
      .then(() => {
        toast.success("Notice deleted successfully!");
        setShowDeleteModal(false);
        setNoticeToDelete(null);
        fetchNotices();
      })
      .catch(() => toast.error("Failed to delete notice"));
  };

  return (
    <>
      <style>{`
        body { background: #f4f6f9; }
        .notice-page { padding: 25px; }
        .card { background: #fff; border-radius: 8px; padding: 20px; box-shadow: 0 2px 5px rgba(0,0,0,0.08); }
        .title { font-size: 20px; font-weight: 600; margin-bottom: 15px; }
        .btn-add { background: #28a745; color: #fff; font-size: 14px; padding: 8px 14px; border: none; border-radius: 4px; }
        .action-btn { width: 32px; height: 32px; display: inline-flex; align-items: center; justify-content: center; border-radius: 50%; cursor: pointer; color: #fff; margin-right: 8px; }
        .edit-btn { background: #3498db; }
        .delete-btn { background: #e74c3c; }
        .modal-backdrop-custom { position: fixed; inset:0; background: rgba(0,0,0,0.5); display:flex; justify-content:center; align-items:center; z-index:999; }
        .modal-content-custom { width: 450px; background:#fff; padding:20px; border-radius:6px; box-shadow:0 4px 10px rgba(0,0,0,0.2); }
      `}</style>

      <div className="notice-page">
        <div className="card">
          <div className="d-flex justify-content-between align-items-center mb-3">
            <span className="title">Notices</span>
            <button className="btn-add" onClick={() => setShowCreateModal(true)}>
              Add New Notice +
            </button>
          </div>

          <div className="d-flex justify-content-end mb-2">
            <span className="me-2">Search:</span>
            <input
              type="text"
              className="form-control"
              style={{ width: 200 }}
              value={search}
              onChange={(e) => setSearch(e.target.value)}
            />
          </div>

          <table className="table table-bordered">
            <thead>
              <tr>
                <th>Id</th>
                <th>Notice</th>
                <th>Created On</th>
                <th>Action</th>
              </tr>
            </thead>
            <tbody>
              {notices.length === 0 && (
                <tr>
                  <td colSpan="4" className="text-center">
                    No notices found
                  </td>
                </tr>
              )}

              {notices.map((n) => (
                <tr key={n.id}>
                  <td>{n.id}</td>
                  <td>{n.message}</td>
                  <td>{new Date(n.createdAt).toLocaleDateString()}</td>
                  <td>
                    <span
                      className="action-btn edit-btn"
                      onClick={() => {
                        setEditNotice(n);
                        setShowEditModal(true);
                      }}
                    >
                      ✎
                    </span>
                    <span
                      className="action-btn delete-btn"
                      onClick={() => {
                        setNoticeToDelete(n);
                        setShowDeleteModal(true);
                      }}
                    >
                      ✕
                    </span>
                  </td>
                </tr>
              ))}
            </tbody>
          </table>
        </div>
      </div>

      {/* CREATE MODAL */}
      {showCreateModal && (
        <div className="modal-backdrop-custom">
          <div className="modal-content-custom">
            <h5>Add Notice</h5>
            <form onSubmit={handleCreateSubmit}>
              <textarea
                className="form-control mb-3"
                rows="3"
                placeholder="Enter notice message"
                value={newNotice.message}
                onChange={(e) =>
                  setNewNotice({ message: e.target.value })
                }
                required
              ></textarea>
              <button className="btn btn-primary me-2" type="submit">
                Save
              </button>
              <button
                className="btn btn-secondary"
                onClick={() => setShowCreateModal(false)}
                type="button"
              >
                Cancel
              </button>
            </form>
          </div>
        </div>
      )}

      {/* EDIT MODAL */}
      {showEditModal && editNotice && (
        <div className="modal-backdrop-custom">
          <div className="modal-content-custom">
            <h5>Edit Notice</h5>
            <form onSubmit={handleEditSubmit}>
              <textarea
                className="form-control mb-3"
                rows="3"
                value={editNotice.message}
                onChange={(e) =>
                  setEditNotice({ ...editNotice, message: e.target.value })
                }
                required
              ></textarea>

              <button className="btn btn-primary me-2" type="submit">
                Update
              </button>
              <button
                className="btn btn-secondary"
                onClick={() => setShowEditModal(false)}
                type="button"
              >
                Cancel
              </button>
            </form>
          </div>
        </div>
      )}

      {/* DELETE CONFIRM MODAL */}
      {showDeleteModal && noticeToDelete && (
        <div className="modal-backdrop-custom">
          <div className="modal-content-custom">
            <h5>Delete Notice</h5>
            <p>Are you sure you want to delete this notice?</p>

            <div className="d-flex justify-content-end">
              <button
                className="btn btn-secondary me-2"
                onClick={() => setShowDeleteModal(false)}
              >
                Cancel
              </button>
              <button className="btn btn-danger" onClick={handleConfirmDelete}>
                Delete
              </button>
            </div>
          </div>
        </div>
      )}

      <ToastContainer />
    </>
  );
};

export default AdminNotices;
