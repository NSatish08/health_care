const express = require("express");
const cors = require("cors");

const app = express();
app.use(cors());
app.use(express.json());

app.post("/api/nutrition/calculate", (req, res) => {
  const { age, weight, height, gender } = req.body;
  const a = Number(age || 0);
  const w = Number(weight || 0);
  const h = Number(height || 0);
  const g = (gender || "male").toLowerCase();

  // Mifflin-St Jeor BMR
  let bmr = 10 * w + 6.25 * h - 5 * a + (g === "male" ? 5 : -161);
  if (!isFinite(bmr)) bmr = 1500;

  // Use sedentary multiplier as default
  const dailyCalories = Math.round(bmr * 1.2);
  const proteinGrams = Math.max(40, Math.round(w * 1.6));

  res.json({ dailyCalories, proteinGrams });
});

const port = process.env.PORT || 8080;
app.listen(port, () =>
  console.log(`Nutrition stub listening on http://localhost:${port}`),
);
