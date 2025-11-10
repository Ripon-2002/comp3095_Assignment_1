db = db.getSiblingDB('goaldb');
db.goals.insertMany([
  { title: "Meditate daily", description: "5 min/day", status: "in-progress", category: "mindfulness", targetDate: "2025-12-31" }
]);
