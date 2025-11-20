import React, { useEffect, useState } from "react";
import adminService from "../../../services/adminService";

const PAGE_SIZE = 10;

const AdminTickets = () => {
  const [tickets, setTickets] = useState([]);

  const [startDate, setStartDate] = useState("");
  const [endDate, setEndDate] = useState("");
  const [search, setSearch] = useState("");

  const [page, setPage] = useState(0);
  const [totalPages, setTotalPages] = useState(1);

  const [showFilterRow, setShowFilterRow] = useState(false);
  const [showCreateModal, setShowCreateModal] = useState(false);
  const [showEditModal, setShowEditModal] = useState(false);
  const [showDeleteModal, setShowDeleteModal] = useState(false);

  const [newTicket, setNewTicket] = useState({
    title: "",
    description: "",
    startDate: "",
    endDate: "",
    startTime: "",
    endTime: "",
    color: "#00bcd4",
    status: "OPEN",
    createdBy: "",
    location: "",
  });

  const [editTicket, setEditTicket] = useState(null);
  const [ticketToDelete, setTicketToDelete] = useState(null);

  // ===== Fetch tickets from backend via adminService =====
  const fetchTickets = () => {
    adminService
      .getTickets({
        page,
        size: PAGE_SIZE,
        search,
        startDate,
        endDate,
      })
      .then((res) => {
        const data = res.data;
        setTickets(data.content || data);
        setTotalPages(data.totalPages || 1);
      })
      .catch((err) => {
        console.error("Error fetching tickets:", err);
      });
  };

  useEffect(() => {
    fetchTickets();
    // eslint-disable-next-line react-hooks/exhaustive-deps
  }, [page]);

  const handleApplyFilters = () => {
    setPage(0);
    fetchTickets();
  };

  // ===== Stats based on tickets array =====
  const totalTickets = tickets.length;
  const openTickets = tickets.filter(
    (t) => String(t.status).toUpperCase() === "OPEN"
  ).length;
  const pendingTickets = tickets.filter(
    (t) => String(t.status).toUpperCase() === "PENDING"
  ).length;
  const resolvedTickets = tickets.filter(
    (t) => String(t.status).toUpperCase() === "RESOLVED"
  ).length;
  const closedTickets = tickets.filter((t) =>
    ["CLOSED"].includes(String(t.status).toUpperCase())
  ).length;

  const getStatusBadgeClass = (status) => {
    const s = String(status || "").toUpperCase();
    if (s === "RESOLVED" || s === "CLOSED") return "badge bg-success";
    if (s === "PENDING") return "badge bg-warning text-dark";
    if (s === "OPEN") return "badge bg-danger";
    return "badge bg-secondary";
  };

  // ===== Create Ticket Handlers =====
  const handleCreateChange = (e) => {
    const { name, value } = e.target;
    setNewTicket((prev) => ({ ...prev, [name]: value }));
  };

  const handleCreateSubmit = (e) => {
    e.preventDefault();
    adminService
      .addTicket(newTicket)
      .then(() => {
        setShowCreateModal(false);
        setNewTicket({
          title: "",
          description: "",
          startDate: "",
          endDate: "",
          startTime: "",
          endTime: "",
          color: "#00bcd4",
          status: "OPEN",
          createdBy: "",
          location: "",
        });
        fetchTickets();
      })
      .catch((err) => console.error("Create ticket error:", err));
  };

  // ===== Edit Ticket Handlers =====
  const openEditModal = (ticket) => {
    setEditTicket({ ...ticket });
    setShowEditModal(true);
  };

  const handleEditChange = (e) => {
    const { name, value } = e.target;
    setEditTicket((prev) => ({ ...prev, [name]: value }));
  };

  const handleEditSubmit = (e) => {
    e.preventDefault();
    if (!editTicket || !editTicket.id) return;

    adminService
      .updateTicket(editTicket.id, editTicket)
      .then(() => {
        setShowEditModal(false);
        setEditTicket(null);
        fetchTickets();
      })
      .catch((err) => console.error("Update ticket error:", err));
  };

  // ===== Delete Ticket Handlers =====
  const openDeleteModal = (ticket) => {
    setTicketToDelete(ticket);
    setShowDeleteModal(true);
  };

  const handleConfirmDelete = () => {
    if (!ticketToDelete || !ticketToDelete.id) return;

    adminService
      .deleteTicket(ticketToDelete.id)
      .then(() => {
        setShowDeleteModal(false);
        setTicketToDelete(null);
        fetchTickets();
      })
      .catch((err) => console.error("Delete ticket error:", err));
  };

  return (
    <>
      {/* ========================= INLINE CSS (Style A) ========================= */}
      <style>{`
        body {
          background: #303030;
        }

        .tickets-page-wrapper {
          padding: 20px 30px;
          background: #f1f4f8;
          min-height: 100vh;
        }

        .tickets-card {
          background: #fff;
          border-radius: 4px;
          box-shadow: 0 2px 5px rgba(0,0,0,0.08);
          padding: 20px 20px 15px;
          margin-bottom: 20px;
        }

        .tickets-card-header {
          font-size: 16px;
          font-weight: 600;
          margin-bottom: 15px;
        }

        .stat-box {
          color: #fff;
          padding: 18px 15px;
          border-radius: 3px;
          display: flex;
          flex-direction: column;
          justify-content: center;
          height: 90px;
        }

        .stat-title {
          font-size: 12px;
          text-transform: uppercase;
          letter-spacing: 0.5px;
        }

        .stat-value {
          font-size: 26px;
          font-weight: 600;
        }

        .tickets-header-actions .btn {
          font-size: 13px;
          padding: 6px 14px;
          border-radius: 3px;
          font-weight: 600;
        }

        .btn-create {
          background: #3498db;
          color: #fff;
          border: none;
          margin-right: 5px;
        }

        .btn-filter {
          background: #e74c3c;
          color: #fff;
          border: none;
        }

        .tickets-table-card {
          margin-top: 10px;
        }

        .tickets-title {
          font-size: 16px;
          font-weight: 600;
        }

        table thead th {
          font-size: 13px;
          font-weight: 600;
          background: #f9fafc;
        }

        table tbody td {
          font-size: 13px;
          vertical-align: middle;
        }

        .action-btn {
          width: 28px;
          height: 28px;
          border-radius: 50%;
          display: inline-flex;
          align-items: center;
          justify-content: center;
          color: #fff;
          margin-right: 6px;
          cursor: pointer;
          border: 1px solid rgba(255,255,255,0.8);
          font-size: 13px;
        }

        .action-edit {
          background: #3498db;
        }

        .action-delete {
          background: #e74c3c;
        }

        .pagination-area {
          display: flex;
          justify-content: space-between;
          align-items: center;
          margin-top: 8px;
        }

        .pagination-btn {
          padding: 4px 10px;
          border-radius: 3px;
          background: #fff;
          border: 1px solid #d1d5db;
          margin: 0 2px;
          font-size: 12px;
        }

        .pagination-btn.active {
          background: #3498db;
          color: #fff;
          border-color: #3498db;
        }

        .filter-row-inline label {
          font-size: 12px;
          font-weight: 600;
          margin-bottom: 3px;
        }

        .modal-backdrop-custom {
          position: fixed;
          inset: 0;
          background: rgba(0,0,0,0.55);
          display: flex;
          align-items: center;
          justify-content: center;
          z-index: 1050;
        }

        .modal-content-custom {
          background: #fff;
          border-radius: 4px;
          width: 550px;
          max-width: 100%;
          padding: 15px 20px;
          box-shadow: 0 4px 12px rgba(0,0,0,0.2);
        }

        .modal-header-custom {
          display: flex;
          justify-content: space-between;
          align-items: center;
          margin-bottom: 10px;
        }

        .modal-header-custom h5 {
          margin: 0;
        }

        .close-btn {
          border: none;
          background: transparent;
          font-size: 18px;
        }
      `}</style>

      {/* ========================= PAGE BODY ========================= */}
      <div className="tickets-page-wrapper">
        {/* TOP: STATS + DATE FILTER */}
        <div className="tickets-card">
          <div className="tickets-card-header">Select Date Range</div>
          <div className="mb-3 d-flex gap-2" style={{ maxWidth: 420 }}>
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
            <button
              className="btn btn-sm btn-primary ms-2"
              onClick={handleApplyFilters}
            >
              Apply
            </button>
          </div>

          <div className="row">
            {/* STATS BOXES */}
            <div className="col-md-12">
              <div className="row g-2">
                <div className="col-md-2 col-sm-4">
                  <div className="stat-box" style={{ background: "#4b5563" }}>
                    <span className="stat-title">Total Tickets</span>
                    <span className="stat-value">{totalTickets}</span>
                  </div>
                </div>
                <div className="col-md-2 col-sm-4">
                  <div className="stat-box" style={{ background: "#ef4444" }}>
                    <span className="stat-title">Open</span>
                    <span className="stat-value">{openTickets}</span>
                  </div>
                </div>
                <div className="col-md-2 col-sm-4">
                  <div className="stat-box" style={{ background: "#f97316" }}>
                    <span className="stat-title">Pending</span>
                    <span className="stat-value">{pendingTickets}</span>
                  </div>
                </div>
                <div className="col-md-2 col-sm-4">
                  <div className="stat-box" style={{ background: "#2563eb" }}>
                    <span className="stat-title">Resolved</span>
                    <span className="stat-value">{resolvedTickets}</span>
                  </div>
                </div>
                <div className="col-md-2 col-sm-4">
                  <div className="stat-box" style={{ background: "#16a34a" }}>
                    <span className="stat-title">Closed</span>
                    <span className="stat-value">{closedTickets}</span>
                  </div>
                </div>
              </div>
            </div>
          </div>
        </div>

        {/* BOTTOM: TICKETS TABLE */}
        <div className="tickets-card tickets-table-card">
          <div className="d-flex justify-content-between align-items-center mb-2">
            <div className="tickets-title">Tickets</div>
            <div className="tickets-header-actions">
              <button
                className="btn btn-create"
                onClick={() => setShowCreateModal(true)}
              >
                Create Ticket +
              </button>
              <button
                className="btn btn-filter"
                onClick={() => setShowFilterRow((prev) => !prev)}
              >
                Filter Results
              </button>
            </div>
          </div>

          {/* Extra filter row */}
          {showFilterRow && (
            <div className="row filter-row-inline mb-3">
              <div className="col-md-4">
                <label>Start Date</label>
                <input
                  type="date"
                  className="form-control"
                  value={startDate}
                  onChange={(e) => setStartDate(e.target.value)}
                />
              </div>
              <div className="col-md-4">
                <label>End Date</label>
                <input
                  type="date"
                  className="form-control"
                  value={endDate}
                  onChange={(e) => setEndDate(e.target.value)}
                />
              </div>
              <div className="col-md-4 d-flex align-items-end">
                <button
                  className="btn btn-apply w-100"
                  onClick={handleApplyFilters}
                >
                  Apply Filters
                </button>
              </div>
            </div>
          )}

          {/* Search bar */}
          <div className="d-flex justify-content-end mb-2">
            <span className="me-2">Search:</span>
            <input
              type="text"
              className="form-control form-control-sm"
              style={{ width: 180 }}
              value={search}
              onChange={(e) => setSearch(e.target.value)}
              onKeyDown={(e) => e.key === "Enter" && handleApplyFilters()}
            />
          </div>

          {/* Tickets table */}
          <table className="table table-bordered">
            <thead>
              <tr>
                <th>Ticket #</th>
                <th>Ticket Subject</th>
                <th>Requester Name</th>
                <th>Requested On</th>
                <th>Status</th>
                <th>Location</th>
                <th>Action</th>
              </tr>
            </thead>
            <tbody>
              {tickets.length === 0 && (
                <tr>
                  <td colSpan="7" className="text-center">
                    No tickets found
                  </td>
                </tr>
              )}

              {tickets.map((t, idx) => (
                <tr key={t.id || idx}>
                  <td>{t.id || idx + 1}</td>
                  <td>{t.title}</td>
                  <td>{t.createdBy}</td>
                  <td>
                    {t.startDate
                      ? new Date(t.startDate).toLocaleDateString("en-GB", {
                          day: "2-digit",
                          month: "short",
                          year: "2-digit",
                        })
                      : ""}
                  </td>
                  <td>
                    <span className={getStatusBadgeClass(t.status)}>
                      {t.status}
                    </span>
                  </td>
                  <td>{t.location}</td>
                  <td>
                    <span
                      className="action-btn action-edit"
                      onClick={() => openEditModal(t)}
                    >
                      ✎
                    </span>
                    <span
                      className="action-btn action-delete"
                      onClick={() => openDeleteModal(t)}
                    >
                      ✕
                    </span>
                  </td>
                </tr>
              ))}
            </tbody>
          </table>

          {/* Pagination */}
          <div className="pagination-area">
            <small>Showing {tickets.length} entries</small>
            <div>
              <button
                className="pagination-btn"
                disabled={page === 0}
                onClick={() => setPage((p) => p - 1)}
              >
                Previous
              </button>
              <button className="pagination-btn active">{page + 1}</button>
              <button
                className="pagination-btn"
                disabled={page + 1 >= totalPages}
                onClick={() => setPage((p) => p + 1)}
              >
                Next
              </button>
            </div>
          </div>
        </div>
      </div>

      {/* ========================= CREATE TICKET MODAL ========================= */}
      {showCreateModal && (
        <div className="modal-backdrop-custom">
          <div className="modal-content-custom">
            <div className="modal-header-custom">
              <h5>Create Ticket</h5>
              <button
                className="close-btn"
                onClick={() => setShowCreateModal(false)}
              >
                ✕
              </button>
            </div>

            <form onSubmit={handleCreateSubmit}>
              <div className="row g-2 mb-2">
                <div className="col-md-6">
                  <label className="form-label">Title</label>
                  <input
                    type="text"
                    name="title"
                    className="form-control"
                    value={newTicket.title}
                    onChange={handleCreateChange}
                    required
                  />
                </div>
                <div className="col-md-6">
                  <label className="form-label">Requester (Created By)</label>
                  <input
                    type="text"
                    name="createdBy"
                    className="form-control"
                    value={newTicket.createdBy}
                    onChange={handleCreateChange}
                    required
                  />
                </div>
              </div>

              <div className="mb-2">
                <label className="form-label">Description</label>
                <textarea
                  name="description"
                  className="form-control"
                  rows="2"
                  value={newTicket.description}
                  onChange={handleCreateChange}
                />
              </div>

              <div className="row g-2 mb-2">
                <div className="col-md-3">
                  <label className="form-label">Start Date</label>
                  <input
                    type="date"
                    name="startDate"
                    className="form-control"
                    value={newTicket.startDate}
                    onChange={handleCreateChange}
                    required
                  />
                </div>
                <div className="col-md-3">
                  <label className="form-label">End Date</label>
                  <input
                    type="date"
                    name="endDate"
                    className="form-control"
                    value={newTicket.endDate}
                    onChange={handleCreateChange}
                  />
                </div>
                <div className="col-md-3">
                  <label className="form-label">Start Time</label>
                  <input
                    type="time"
                    name="startTime"
                    className="form-control"
                    value={newTicket.startTime}
                    onChange={handleCreateChange}
                  />
                </div>
                <div className="col-md-3">
                  <label className="form-label">End Time</label>
                  <input
                    type="time"
                    name="endTime"
                    className="form-control"
                    value={newTicket.endTime}
                    onChange={handleCreateChange}
                  />
                </div>
              </div>

              <div className="row g-2 mb-2">
                <div className="col-md-4">
                  <label className="form-label">Status</label>
                  <select
                    name="status"
                    className="form-select"
                    value={newTicket.status}
                    onChange={handleCreateChange}
                  >
                    <option value="OPEN">OPEN</option>
                    <option value="PENDING">PENDING</option>
                    <option value="RESOLVED">RESOLVED</option>
                    <option value="CLOSED">CLOSED</option>
                    <option value="UPCOMING">UPCOMING</option>
                  </select>
                </div>
                <div className="col-md-4">
                  <label className="form-label">Location</label>
                  <input
                    type="text"
                    name="location"
                    className="form-control"
                    value={newTicket.location}
                    onChange={handleCreateChange}
                  />
                </div>
                <div className="col-md-4">
                  <label className="form-label">Color</label>
                  <input
                    type="color"
                    name="color"
                    className="form-control form-control-color"
                    value={newTicket.color}
                    onChange={handleCreateChange}
                  />
                </div>
              </div>

              <div className="d-flex justify-content-end mt-3">
                <button
                  type="button"
                  className="btn btn-secondary btn-sm me-2"
                  onClick={() => setShowCreateModal(false)}
                >
                  Cancel
                </button>
                <button type="submit" className="btn btn-primary btn-sm">
                  Save Ticket
                </button>
              </div>
            </form>
          </div>
        </div>
      )}

      {/* ========================= EDIT TICKET MODAL ========================= */}
      {showEditModal && editTicket && (
        <div className="modal-backdrop-custom">
          <div className="modal-content-custom">
            <div className="modal-header-custom">
              <h5>Edit Ticket</h5>
              <button
                className="close-btn"
                onClick={() => {
                  setShowEditModal(false);
                  setEditTicket(null);
                }}
              >
                ✕
              </button>
            </div>

            <form onSubmit={handleEditSubmit}>
              <div className="row g-2 mb-2">
                <div className="col-md-6">
                  <label className="form-label">Title</label>
                  <input
                    type="text"
                    name="title"
                    className="form-control"
                    value={editTicket.title || ""}
                    onChange={handleEditChange}
                    required
                  />
                </div>
                <div className="col-md-6">
                  <label className="form-label">Requester (Created By)</label>
                  <input
                    type="text"
                    name="createdBy"
                    className="form-control"
                    value={editTicket.createdBy || ""}
                    onChange={handleEditChange}
                    required
                  />
                </div>
              </div>

              <div className="mb-2">
                <label className="form-label">Description</label>
                <textarea
                  name="description"
                  className="form-control"
                  rows="2"
                  value={editTicket.description || ""}
                  onChange={handleEditChange}
                />
              </div>

              <div className="row g-2 mb-2">
                <div className="col-md-3">
                  <label className="form-label">Start Date</label>
                  <input
                    type="date"
                    name="startDate"
                    className="form-control"
                    value={editTicket.startDate || ""}
                    onChange={handleEditChange}
                    required
                  />
                </div>
                <div className="col-md-3">
                  <label className="form-label">End Date</label>
                  <input
                    type="date"
                    name="endDate"
                    className="form-control"
                    value={editTicket.endDate || ""}
                    onChange={handleEditChange}
                  />
                </div>
                <div className="col-md-3">
                  <label className="form-label">Start Time</label>
                  <input
                    type="time"
                    name="startTime"
                    className="form-control"
                    value={editTicket.startTime || ""}
                    onChange={handleEditChange}
                  />
                </div>
                <div className="col-md-3">
                  <label className="form-label">End Time</label>
                  <input
                    type="time"
                    name="endTime"
                    className="form-control"
                    value={editTicket.endTime || ""}
                    onChange={handleEditChange}
                  />
                </div>
              </div>

              <div className="row g-2 mb-2">
                <div className="col-md-4">
                  <label className="form-label">Status</label>
                  <select
                    name="status"
                    className="form-select"
                    value={editTicket.status || "OPEN"}
                    onChange={handleEditChange}
                  >
                    <option value="OPEN">OPEN</option>
                    <option value="PENDING">PENDING</option>
                    <option value="RESOLVED">RESOLVED</option>
                    <option value="CLOSED">CLOSED</option>
                    <option value="UPCOMING">UPCOMING</option>
                  </select>
                </div>
                <div className="col-md-4">
                  <label className="form-label">Location</label>
                  <input
                    type="text"
                    name="location"
                    className="form-control"
                    value={editTicket.location || ""}
                    onChange={handleEditChange}
                  />
                </div>
                <div className="col-md-4">
                  <label className="form-label">Color</label>
                  <input
                    type="color"
                    name="color"
                    className="form-control form-control-color"
                    value={editTicket.color || "#00bcd4"}
                    onChange={handleEditChange}
                  />
                </div>
              </div>

              <div className="d-flex justify-content-end mt-3">
                <button
                  type="button"
                  className="btn btn-secondary btn-sm me-2"
                  onClick={() => {
                    setShowEditModal(false);
                    setEditTicket(null);
                  }}
                >
                  Cancel
                </button>
                <button type="submit" className="btn btn-primary btn-sm">
                  Update Ticket
                </button>
              </div>
            </form>
          </div>
        </div>
      )}

      {/* ========================= DELETE CONFIRM MODAL ========================= */}
      {showDeleteModal && ticketToDelete && (
        <div className="modal-backdrop-custom">
          <div className="modal-content-custom" style={{ maxWidth: 400 }}>
            <div className="modal-header-custom">
              <h5>Delete Ticket</h5>
              <button
                className="close-btn"
                onClick={() => {
                  setShowDeleteModal(false);
                  setTicketToDelete(null);
                }}
              >
                ✕
              </button>
            </div>
            <div className="mb-3">
              Are you sure you want to delete ticket{" "}
              <strong>{ticketToDelete.title}</strong>?
            </div>
            <div className="d-flex justify-content-end">
              <button
                className="btn btn-secondary btn-sm me-2"
                onClick={() => {
                  setShowDeleteModal(false);
                  setTicketToDelete(null);
                }}
              >
                Cancel
              </button>
              <button
                className="btn btn-danger btn-sm"
                onClick={handleConfirmDelete}
              >
                Delete
              </button>
            </div>
          </div>
        </div>
      )}
    </>
  );
};

export default AdminTickets;
