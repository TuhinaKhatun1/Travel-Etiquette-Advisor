import axios from "axios";

export const api = axios.create({
  baseURL: "/api", // 👈 IMPORTANT (no localhost here)
  headers: {
    "Content-Type": "application/json",
  },
});
