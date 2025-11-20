// src/pages/admin/task-calendar/AdminTaskCalendar.js
import React, { useEffect, useState, useCallback } from "react";
import adminService from "../../../services/adminService";
import Swal from "sweetalert2";

export default function AdminTaskCalendar() {
  const [viewDate, setViewDate] = useState(new Date());
  const [tasksByDate, setTasksByDate] = useState({});

  const [loading, setLoading] = useState(true); // ✅ now used

  // modals
  const [showCreate, setShowCreate] = useState(false);
  const [showEdit, setShowEdit] = useState(false);
  const [showList, setShowList] = useState(false);
  const [listDate, setListDate] = useState("");
  const [editTask, setEditTask] = useState(null);

  const emptyForm = {
    title: "",
    projectName: "",
    taskName: "",
    assignee: "",
    startDate: "",
    dueDate: "",
    status: "INCOMPLETE",
    description: "",
  };

  const [form, setForm] = useState(emptyForm);

  /* ------------------------------
     Helpers
  ------------------------------ */
  function toISO(dateLike) {
    if (!dateLike) return "";
    const d = new Date(dateLike);
    if (isNaN(d)) return "";
    return d.toISOString().split("T")[0];
  }

  /* ------------------------------
     Map tasks by date
  ------------------------------ */
  const mapTasksByDate = useCallback((tasks) => {
    const map = {};
    tasks.forEach((t) => {
      const start = toISO(t.startDate);
      const end = toISO(t.dueDate || t.startDate);
      if (!start) return;
      let d = new Date(start);
      const last = new Date(end);
      while (d <= last) {
        const key = toISO(d);
        if (!map[key]) map[key] = [];
        map[key].push(t);
        d.setDate(d.getDate() + 1);
      }
    });
    setTasksByDate(map);
  }, []);

  /* ------------------------------
     Load tasks
  ------------------------------ */
  const loadTasks = useCallback(async () => {
    setLoading(true); // ✅ used

    try {
      const res = await adminService.getTasks();
      const data = res?.data || [];
      mapTasksByDate(data);
    } catch (err) {
      console.error(err);
      Swal.fire("Error", "Failed to load tasks", "error");
    } finally {
      setLoading(false); // ✅ used
    }
  }, [mapTasksByDate]);

  useEffect(() => {
    injectStyles();
    loadTasks();
  }, [loadTasks]);

  /* ------------------------------
     Navigation
  ------------------------------ */
  const prevMonth = () =>
    setViewDate((d) => new Date(d.getFullYear(), d.getMonth() - 1, 1));

  const nextMonth = () =>
    setViewDate((d) => new Date(d.getFullYear(), d.getMonth() + 1, 1));

  const setToday = () => setViewDate(new Date());

  const displayMonthYear = (date) =>
    date.toLocaleString("default", { month: "long", year: "numeric" });

  /* ------------------------------
     Create / Edit / Delete
  ------------------------------ */
  function openCreateFor(dateISO) {
    setForm({ ...emptyForm, startDate: dateISO, dueDate: dateISO });
    setShowCreate(true);
  }

  function openEdit(t) {
    setEditTask(t);
    setForm({
      title: t.title,
      projectName: t.projectName,
      taskName: t.taskName,
      assignee: t.assignee,
      startDate: toISO(t.startDate),
      dueDate: toISO(t.dueDate),
      status: t.status,
      description: t.description,
    });
    setShowEdit(true);
  }

  function openList(dateISO) {
    setListDate(dateISO);
    setShowList(true);
  }

  function handleFormChange(e) {
    const { name, value } = e.target;
    setForm((prev) => ({ ...prev, [name]: value }));
  }

  async function submitCreate(e) {
    e.preventDefault();
    try {
      await adminService.addTask(form);
      Swal.fire("Success", "Task created", "success");
      setShowCreate(false);
      loadTasks();
    } catch (err) {
      Swal.fire("Error", "Failed to create task", "error");
    }
  }

  async function submitEdit(e) {
    e.preventDefault();
    try {
      await adminService.updateTask(editTask.id, form);
      Swal.fire("Success", "Task updated", "success");
      setShowEdit(false);
      loadTasks();
    } catch (err) {
      Swal.fire("Error", "Failed to update task", "error");
    }
  }

  async function handleDelete(id) {
    const ok = await Swal.fire({
      title: "Delete?",
      icon: "warning",
      showCancelButton: true,
      confirmButtonText: "Delete",
    });

    if (ok.isConfirmed) {
      await adminService.deleteTask(id);
      loadTasks();
      Swal.fire("Deleted", "Task removed", "success");
    }
  }

  /* ------------------------------
     Drag & Drop
  ------------------------------ */
  function onDragStart(e, task, date) {
    e.dataTransfer.setData("task", JSON.stringify({ id: task.id }));
  }

  async function onDrop(e, targetDate) {
    e.preventDefault();
    const data = e.dataTransfer.getData("task");
    if (!data) return;

    const { id } = JSON.parse(data);
    await adminService.updateTask(id, {
      startDate: targetDate,
      dueDate: targetDate,
    });

    loadTasks();
  }

  const allowDrop = (e) => e.preventDefault();

  /* ------------------------------
     Calendar generation
  ------------------------------ */
  const year = viewDate.getFullYear();
  const month = viewDate.getMonth();
  const first = new Date(year, month, 1);
  const startDay = first.getDay();

  const calendarCells = [];
  let day = 1 - startDay;

  for (let w = 0; w < 6; w++) {
    const week = [];
    for (let d = 0; d < 7; d++) {
      const dt = new Date(year, month, day);

      week.push({
        iso: toISO(dt),
        number: dt.getDate(),
        inMonth: dt.getMonth() === month,
      });

      day++;
    }
    calendarCells.push(week);
  }

  /* ------------------------------
     Render
  ------------------------------ */
  return (
    <>
      {/* ⭐ LOADING INDICATOR (FIXED ESLINT WARNING) */}
      {loading && (
        <div
          style={{
            padding: "10px",
            background: "#faf6ff",
            color: "#6f2fa1",
            fontWeight: 600,
            textAlign: "center",
            borderRadius: 6,
            marginBottom: 8,
          }}
        >
          Loading...
        </div>
      )}

      <div className="taskcal-wrapper">
        <div className="taskcal-heading">
          <div>
            <h3>TASK CALENDAR</h3>
            <p>Click date to create — Drag tasks to move</p>
          </div>

          <div className="taskcal-controls">
            <button onClick={prevMonth} className="nav-btn">◀</button>
            <button onClick={setToday} className="today-btn">Today</button>
            <button onClick={nextMonth} className="nav-btn">▶</button>
            <div className="month-title">{displayMonthYear(viewDate)}</div>

            <button className="refresh" onClick={loadTasks}>⟲</button>
          </div>
        </div>

        {/* WEEK HEADER */}
        <div className="week-header">
          {["SUN", "MON", "TUE", "WED", "THU", "FRI", "SAT"].map((d) => (
            <div key={d} className="week-cell">{d}</div>
          ))}
        </div>

        {/* GRID */}
        <div className="calendar-grid">
          {calendarCells.map((week, wi) => (
            <div key={wi} className="row">
              {week.map((cell) => {
                const tasks = tasksByDate[cell.iso] || [];

                return (
                  <div
                    key={cell.iso}
                    className={`day-cell ${cell.inMonth ? "" : "dim"}`}
                    onClick={() => openCreateFor(cell.iso)}
                    onDrop={(e) => onDrop(e, cell.iso)}
                    onDragOver={allowDrop}
                  >
                    <div className="cell-top">
                      <span className="date-number">{cell.number}</span>

                      <button
                        className="add-day"
                        onClick={(e) => {
                          e.stopPropagation();
                          openCreateFor(cell.iso);
                        }}
                      >
                        ＋
                      </button>
                    </div>

                    <div className="cell-tasks">
                      {tasks.slice(0, 3).map((t) => (
                        <div
                          key={t.id}
                          className={`task-entry ${t.status.toLowerCase()}`}
                          draggable
                          onDragStart={(e) => onDragStart(e, t, cell.iso)}
                          onClick={(e) => {
                            e.stopPropagation();
                            openEdit(t);
                          }}
                        >
                          <span className="task-title">{t.title}</span>

                          <button
                            className="del-btn"
                            onClick={(e) => {
                              e.stopPropagation();
                              handleDelete(t.id);
                            }}
                          >
                            ✕
                          </button>
                        </div>
                      ))}

                      {tasks.length > 3 && (
                        <div
                          className="more-badge"
                          onClick={(e) => {
                            e.stopPropagation();
                            openList(cell.iso);
                          }}
                        >
                          +{tasks.length - 3} more
                        </div>
                      )}
                    </div>
                  </div>
                );
              })}
            </div>
          ))}
        </div>
      </div>

      {/* Create Modal */}
      {showCreate && (
        <CalendarModal
          title="Create Task"
          form={form}
          onClose={() => setShowCreate(false)}
          onSubmit={submitCreate}
          handleFormChange={handleFormChange}
        />
      )}

      {/* Edit Modal */}
      {showEdit && (
        <CalendarModal
          title="Edit Task"
          form={form}
          onClose={() => setShowEdit(false)}
          onSubmit={submitEdit}
          handleFormChange={handleFormChange}
        />
      )}

      {/* List Modal / +N more */}
      {showList && (
        <TaskListModal
          dateISO={listDate}
          tasks={tasksByDate[listDate] || []}
          onClose={() => setShowList(false)}
          onEdit={(t) => {
            setShowList(false);
            openEdit(t);
          }}
          onDelete={handleDelete}
        />
      )}
    </>
  );
}

/* ------------------------------------------------
   CalendarModal (Create/Edit)
------------------------------------------------ */
function CalendarModal({ title, form, onClose, onSubmit, handleFormChange }) {
  return (
    <div className="modal-backdrop" onClick={onClose}>
      <form className="modal-box" onClick={(e) => e.stopPropagation()} onSubmit={onSubmit}>
        <h3>{title}</h3>

        <label>Title *</label>
        <input name="title" value={form.title} required onChange={handleFormChange} />

        <label>Project</label>
        <input name="projectName" value={form.projectName} onChange={handleFormChange} />

        <label>Task Name</label>
        <input name="taskName" value={form.taskName} onChange={handleFormChange} />

        <label>Assignee</label>
        <input name="assignee" value={form.assignee} onChange={handleFormChange} />

        <label>Start Date *</label>
        <input type="date" name="startDate" required value={form.startDate} onChange={handleFormChange} />

        <label>Due Date *</label>
        <input type="date" name="dueDate" required value={form.dueDate} onChange={handleFormChange} />

        <label>Status</label>
        <select name="status" value={form.status} onChange={handleFormChange}>
          <option value="INCOMPLETE">INCOMPLETE</option>
          <option value="COMPLETE">COMPLETE</option>
        </select>

        <label>Description</label>
        <textarea name="description" value={form.description} onChange={handleFormChange} />

        <div className="modal-actions">
          <button type="submit">Save</button>
          <button type="button" onClick={onClose}>Cancel</button>
        </div>
      </form>
    </div>
  );
}

/* ------------------------------------------------
   TaskListModal (for "+N more")
------------------------------------------------ */
function TaskListModal({ dateISO, tasks, onClose, onEdit, onDelete }) {
  return (
    <div className="modal-backdrop" onClick={onClose}>
      <div className="modal-box" onClick={(e) => e.stopPropagation()}>
        <h3>Tasks on {dateISO}</h3>

        <div style={{ maxHeight: "300px", overflowY: "auto" }}>
          {tasks.map((t) => (
            <div key={t.id} className="list-row">
              <div>
                <strong>{t.title}</strong>
                <div style={{ fontSize: 12 }}>{t.assignee || ""}</div>
              </div>

              <div>
                <button onClick={() => onEdit(t)}>Edit</button>
                <button onClick={() => onDelete(t.id)}>Delete</button>
              </div>
            </div>
          ))}
        </div>

        <div className="modal-actions">
          <button onClick={onClose}>Close</button>
        </div>
      </div>
    </div>
  );
}

/* ------------------------------------------------
   CSS Injector
------------------------------------------------ */
function injectStyles() {
  if (document.getElementById("taskcal-css")) return;

  const css = `
  .taskcal-wrapper { padding:20px; font-family:Inter, sans-serif; }

  .taskcal-heading { display:flex; justify-content:space-between; align-items:center; }
  .taskcal-controls { display:flex; align-items:center; gap:8px; }
  .nav-btn, .today-btn, .refresh { padding:6px 10px; border:1px solid #ddd; background:white; cursor:pointer; border-radius:6px; }

  .week-header { display:grid; grid-template-columns:repeat(7,1fr); background:#6f2fa1; color:white; padding:6px; border-radius:6px; margin-bottom:6px; }
  .week-cell { text-align:center; font-weight:600; }

  .calendar-grid { border:1px solid #eee; border-radius:6px; overflow:hidden; }
  .row { display:grid; grid-template-columns:repeat(7,1fr); min-height:120px; }
  .day-cell { border:1px solid #eee; padding:8px; background:white; position:relative; cursor:pointer; }
  .day-cell.dim { background:#fafafa; color:#aaa; }

  .cell-top { display:flex; justify-content:space-between; }
  .add-day { background:#6f2fa1; color:white; border:none; padding:2px 6px; border-radius:4px; cursor:pointer; }

  .task-entry { padding:6px 8px; border-radius:6px; display:flex; justify-content:space-between; align-items:center; cursor:pointer; }
  .task-entry.incomplete { background:#f1c40f; }
  .task-entry.complete { background:#2ecc71; color:white; }

  .more-badge { margin-top:6px; color:#6f2fa1; font-weight:600; cursor:pointer; }

  .modal-backdrop { position:fixed; inset:0; background:rgba(0,0,0,0.5); display:flex; justify-content:center; align-items:center; }
  .modal-box { background:white; padding:20px; width:420px; border-radius:8px; max-height:90vh; overflow:auto; }

  .list-row { display:flex; justify-content:space-between; padding:10px 0; border-bottom:1px dashed #ddd; }

  @media(max-width:768px){
    .row { min-height:80px; }
    .modal-box { width:90%; }
  }
  `;

  const style = document.createElement("style");
  style.id = "taskcal-css";
  style.innerHTML = css;
  document.head.appendChild(style);
}
