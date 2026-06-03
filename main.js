// ===============================
// 1. JavaScript Basics & Setup
// ===============================

// Log welcome message
console.log("Welcome to the Community Portal");

// Alert when page fully loads
window.onload = function () {
  alert("Community Portal Loaded Successfully!");
};

// ===============================
// 2. Syntax, Data Types, Operators
// ===============================

const portalName = "Local Community Event Portal";
const todayDate = "27 July 2026";
let availableSeats = 50;

// Template literals
console.log(`Welcome to ${portalName} - Date: ${todayDate}`);

// Seat management
availableSeats--;
console.log(`Seats remaining: ${availableSeats}`);

// ===============================
// 5. Objects and Prototypes
// ===============================

class Event {
  constructor(name, date, category, location, seats) {
    this.name = name;
    this.date = date;
    this.category = category;
    this.location = location;
    this.seats = seats;
  }
}

// Prototype method
Event.prototype.checkAvailability = function () {
  return this.seats > 0;
};

// Event data
const events = [
  new Event("Tech Meet", "2026-08-10", "Tech", "New York", 10),
  new Event("Music Festival", "2026-08-15", "Music", "Los Angeles", 0),
  new Event("Food Fair", "2026-08-20", "Food", "Chicago", 20),
  new Event("Dance Night", "2025-01-01", "Dance", "Miami", 15)
];

// Object.entries()
events.forEach((event) => {
  console.log(Object.entries(event));
});

// ===============================
// 3. Conditionals, Loops, Error Handling
// ===============================

function displayValidEvents() {
  const today = new Date();

  events.forEach((event) => {
    const eventDate = new Date(event.date);

    if (eventDate > today && event.seats > 0) {
      console.log(`${event.name} is available`);
    } else {
      console.log(`${event.name} is hidden`);
    }
  });
}

displayValidEvents();

// ===============================
// 4. Functions, Scope, Closures
// ===============================

// Add Event
function addEvent(name, date, category, location, seats = 10) {
  const newEvent = new Event(name, date, category, location, seats);
  events.push(newEvent);
}

// Register User
function registerUser(eventName) {
  try {
    const event = events.find((e) => e.name === eventName);

    if (!event) {
      throw new Error("Event not found");
    }

    if (event.seats <= 0) {
      throw new Error("No seats available");
    }

    event.seats--;
    alert(`Registered for ${event.name}`);

    renderEvents();
  } catch (error) {
    console.error(error.message);
    alert(error.message);
  }
}

// Filter Events
function filterEventsByCategory(category, callback) {
  const filtered = events.filter(
    (event) => event.category.toLowerCase() === category.toLowerCase()
  );

  callback(filtered);
}

// Closure Example
function registrationTracker() {
  let totalRegistrations = 0;

  return function () {
    totalRegistrations++;
    console.log(`Total Registrations: ${totalRegistrations}`);
  };
}

const trackMusicRegistration = registrationTracker();

// ===============================
// 6. Arrays and Methods
// ===============================

// Push new event
events.push(
  new Event("Workshop on Baking", "2026-09-01", "Food", "Texas", 25)
);

// Filter only music events
const musicEvents = events.filter(
  (event) => event.category === "Music"
);

console.log(musicEvents);

// Map display cards
const eventCards = events.map(
  (event) => `Workshop on ${event.name}`
);

console.log(eventCards);

// ===============================
// 7. DOM Manipulation
// ===============================

const eventSection = document.querySelector("#events");

function renderEvents(eventList = events) {
  // Remove old cards
  const oldCards = document.querySelectorAll(".dynamic-card");
  oldCards.forEach((card) => card.remove());

  eventList.forEach((event) => {
    const card = document.createElement("div");
    card.classList.add("eventCard", "dynamic-card");

    card.innerHTML = `
      <h3>${event.name}</h3>
      <p>Date: ${event.date}</p>
      <p>Category: ${event.category}</p>
      <p>Location: ${event.location}</p>
      <p>Seats: ${event.seats}</p>
      <button onclick="registerUser('${event.name}')">
        Register
      </button>
    `;

    eventSection.appendChild(card);
  });
}

renderEvents();

// ===============================
// 8. Event Handling
// ===============================

// onchange filter
const eventTypeDropdown = document.querySelector("#eventType");

eventTypeDropdown.onchange = function () {
  const selected = eventTypeDropdown.value;

  if (selected === "") {
    renderEvents(events);
  } else {
    filterEventsByCategory(selected, renderEvents);
  }
};

// keydown search
document.addEventListener("keydown", function (event) {
  const searchText = event.key.toLowerCase();

  const filtered = events.filter((e) =>
    e.name.toLowerCase().includes(searchText)
  );

  renderEvents(filtered);
});

// ===============================
// 9. Async JS, Promises, Async/Await
// ===============================

// Loading spinner text
const loadingText = document.createElement("p");
loadingText.id = "loadingText";
loadingText.innerText = "Loading events...";
document.body.appendChild(loadingText);

// Fetch using then/catch
fetch("https://jsonplaceholder.typicode.com/posts")
  .then((response) => response.json())
  .then((data) => {
    console.log("Fetched data using then():", data);
  })
  .catch((error) => {
    console.error(error);
  });

// Async/Await version
async function fetchEvents() {
  try {
    loadingText.style.display = "block";

    const response = await fetch(
      "https://jsonplaceholder.typicode.com/users"
    );

    const data = await response.json();

    console.log("Fetched using async/await:", data);

    loadingText.style.display = "none";
  } catch (error) {
    console.error(error);
    loadingText.innerText = "Failed to load events";
  }
}

fetchEvents();

// ===============================
// 10. Modern JavaScript Features
// ===============================

// Destructuring
events.forEach(({ name, category }) => {
  console.log(name, category);
});

// Spread operator
const clonedEvents = [...events];

console.log(clonedEvents);

// ===============================
// 11. Working with Forms
// ===============================

const regForm = document.querySelector("#regForm");

regForm.addEventListener("submit", function (event) {
  event.preventDefault();

  const form = event.target;

  const name = form.elements["userName"].value;
  const email = form.elements["userEmail"].value;
  const selectedEvent = form.elements["eventType"].value;

  const confirmMsg = document.querySelector("#confirmMsg");

  // Validation
  if (name === "" || email === "" || selectedEvent === "") {
    confirmMsg.innerHTML = "Please fill all fields";
    confirmMsg.style.color = "red";
    return;
  }

  confirmMsg.innerHTML =
    `Successfully Registered for ${selectedEvent}`;

  confirmMsg.style.color = "green";

  console.log(name, email, selectedEvent);

  // AJAX POST
  sendRegistration({
    name,
    email,
    selectedEvent
  });
});

// ===============================
// 12. AJAX & Fetch API
// ===============================

function sendRegistration(userData) {
  console.log("Sending registration data...", userData);

  setTimeout(() => {
    fetch("https://jsonplaceholder.typicode.com/posts", {
      method: "POST",
      headers: {
        "Content-Type": "application/json"
      },
      body: JSON.stringify(userData)
    })
      .then((response) => response.json())
      .then((data) => {
        console.log("Registration Success:", data);

        alert("Registration submitted successfully!");
      })
      .catch((error) => {
        console.error("Registration Failed:", error);

        alert("Registration failed!");
      });
  }, 2000);
}

// ===============================
// 13. Debugging and Testing
// ===============================

console.log("Debugging Started");

function debugRegistration() {
  console.log("Checking form submission...");
  console.log("Events array:", events);
}

debugRegistration();

// ===============================
// 14. jQuery and JS Frameworks
// ===============================

$(document).ready(function () {

  // jQuery click event
  $("#clearBtn").click(function () {
    $("#regForm")[0].reset();

    $("#confirmMsg").html("Form Cleared");

    $(".eventCard").fadeOut(500).fadeIn(500);
  });

});

// Benefit of React/Vue
console.log(
  "Frameworks like React or Vue help build faster, reusable and scalable UI components."
);

// ===============================
// Character Counter
// ===============================

const userMessage = document.querySelector("#userMessage");
const charCount = document.querySelector("#charCount");

userMessage.addEventListener("input", function () {
  charCount.textContent = userMessage.value.length;
});

// ===============================
// Phone Validation
// ===============================

const phoneNumber = document.querySelector("#phoneNumber");
const phoneError = document.querySelector("#phoneError");

phoneNumber.addEventListener("blur", function () {
  const phonePattern = /^[0-9]{10}$/;

  if (!phonePattern.test(phoneNumber.value)) {
    phoneError.textContent =
      "Enter a valid 10-digit phone number";
  } else {
    phoneError.textContent = "";
  }
});

// ===============================
// Geolocation
// ===============================

const locateBtn = document.querySelector("#locateBtn");

locateBtn.addEventListener("click", function () {

  if (navigator.geolocation) {

    navigator.geolocation.getCurrentPosition(
      function (position) {

        document.querySelector("#locationMsg").innerHTML =
          "Location Found";

        document.querySelector("#locationCoords").innerHTML =
          `Latitude: ${position.coords.latitude},
           Longitude: ${position.coords.longitude}`;
      },

      function () {
        document.querySelector("#locationError").innerHTML =
          "Unable to retrieve location";
      }
    );

  } else {
    alert("Geolocation not supported");
  }
});