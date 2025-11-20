import React, { useState, useEffect } from "react";
import FullCalendar from "@fullcalendar/react";
import dayGridPlugin from "@fullcalendar/daygrid";
import timeGridPlugin from "@fullcalendar/timegrid";
import interactionPlugin from "@fullcalendar/interaction";
import adminService from "../../../services/adminService";

export default function AdminEvents() {
  const [events, setEvents] = useState([]);
  const [calendarRef, setCalendarRef] = useState(null);

  // Load Events from API
  const loadEvents = async () => {
    try {
      const res = await adminService.getEvents();
      const formatted = res.data.map((e) => ({
        id: e.id,
        title: e.title,
        start: e.startDate,
        end: e.endDate,
        backgroundColor: e.color || "#3498db"
      }));
      setEvents(formatted);
    } catch (err) {
      console.error("Error loading events", err);
    }
  };

  useEffect(() => {
    loadEvents();
  }, []);

  // Today button
  const goToday = () => {
    calendarRef.getApi().today();
  };

  // Next button
  const goNext = () => {
    calendarRef.getApi().next();
  };

  // Prev button
  const goPrev = () => {
    calendarRef.getApi().prev();
  };

  // Add Event
  const handleDateClick = async (info) => {
    const title = prompt("Enter event title:");
    if (!title) return;

    const newEvent = {
      title,
      startDate: info.dateStr,
      endDate: info.dateStr,
      color: "#2ecc71"
    };

    try {
      await adminService.addEvent(newEvent);
      loadEvents();
    } catch (err) {
      console.error("Failed to add event", err);
    }
  };

  return (
    <div style={{ padding: "20px" }}>
      <h3>Events</h3>

      {/* Controls */}
      <div style={styles.controlRow}>
        <div style={styles.leftControls}>
          <button style={styles.btn} onClick={goPrev}>← Prev</button>
          <button style={styles.btn} onClick={goToday}>Today</button>
          <button style={styles.btn} onClick={goNext}>Next →</button>
        </div>

        <button style={styles.addBtn} onClick={() => alert("Open Add Event modal")}>
          + Add Event
        </button>
      </div>

      {/* Calendar */}
      <FullCalendar
        plugins={[dayGridPlugin, timeGridPlugin, interactionPlugin]}
        initialView="dayGridMonth"
        headerToolbar={{
          left: "",
          center: "title",
          right: "dayGridMonth,timeGridWeek,timeGridDay"
        }}
        events={events}
        dateClick={handleDateClick}
        ref={(ref) => setCalendarRef(ref)}
        height="80vh"
      />
    </div>
  );
}

const styles = {
  controlRow: {
    display: "flex",
    alignItems: "center",
    marginBottom: "15px",
  },

  leftControls: {
    display: "flex",
    gap: "10px",
  },

  btn: {
    padding: "8px 14px",
    background: "#3498db",
    color: "#fff",
    border: "none",
    borderRadius: "6px",
    cursor: "pointer",
    fontWeight: "500"
  },

  addBtn: {
    marginLeft: "auto",
    padding: "8px 16px",
    background: "#27ae60",
    color: "#fff",
    border: "none",
    borderRadius: "6px",
    cursor: "pointer",
    fontWeight: "600",
  }
};
