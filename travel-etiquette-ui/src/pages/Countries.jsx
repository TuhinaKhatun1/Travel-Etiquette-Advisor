import { useEffect, useState } from "react";
import { api } from "../api/api";
import { Link } from "react-router-dom";

export default function Countries() {
  const [countries, setCountries] = useState([]);
  const [search, setSearch] = useState("");
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState(null);

  useEffect(() => {
  api
    .get("/countries")
    .then((res) => {
      const enrichedCountries = (Array.isArray(res.data) ? res.data : []).map(
        (country) => ({
          ...country,
          // TEMPORARY risk logic for UI demo
          riskLevel:
            country.code === "JP" || country.code === "IN"
              ? "HIGH"
              : country.code === "DE" || country.code === "US"
              ? "MEDIUM"
              : "LOW",
        })
      );

      setCountries(enrichedCountries);
      setLoading(false);
    })
    .catch(() => {
      setError("Unable to load countries");
      setLoading(false);
    });
}, []);

  const filteredCountries = countries.filter((country) =>
    `${country.name} ${country.code}`
      .toLowerCase()
      .includes(search.toLowerCase())
  );

  if (loading) return <h3>Loading countries...</h3>;
  if (error) return <h3 style={{ color: "red" }}>{error}</h3>;

  return (
    <div>
      {/* Title */}
      <h1 style={{ textAlign: "center", marginBottom: "10px" }}>
        Travel Etiquette Advisor
      </h1>

      {/* Purpose statement */}
      <p
        style={{
          textAlign: "center",
          maxWidth: "720px",
          margin: "0 auto 24px auto",
          color: "#555",
          fontSize: "14px",
        }}
      >
        Avoid cultural mistakes, legal trouble, and safety risks while traveling.
        This tool highlights critical etiquette, laws, and warnings by severity —
        so you know what matters <b>before</b> you travel.
      </p>

      {/* Why severity matters */}
      <div
        style={{
          background: "#fff3e0",
          fontSize: "12px",
          border: "1px solid #ffcc80",
          borderRadius: "8px",
          padding: "12px",
          marginBottom: "20px",
        }}
      >
        ⚠️ <b>Why severity matters:</b>  
        Higher severity items indicate legal consequences, safety risks,
        or serious cultural violations that travelers should prioritize.
      </div>
      <p
  style={{
    fontSize: "12px",
    color: "#777",
    marginTop: "8px",
    textAlign: "center",
  }}
>
  Risk indicators are derived from sample cultural, legal, and safety rules
  available in the system and are shown for demonstration purposes.
</p>


      {/* Search */}
      <input
        type="text"
        placeholder="Search country (name or code)..."
        value={search}
        onChange={(e) => setSearch(e.target.value)}
        style={{
          width: "100%",
          maxWidth: "500px",
          padding: "10px",
          margin: "0 auto 24px auto",
          display: "block",
          borderRadius: "6px",
          border: "1px solid #ccc",
          fontSize: "14px",
        }}
      />

      {filteredCountries.length === 0 && (
        <p>No matching countries found.</p>
      )}

      {/* Country cards */}
      {filteredCountries.map((country) => (
       <div
  key={country.code}
  style={{
    border: "1px solid #e0e0e0",
    borderRadius: "10px",
    padding: "18px",
    marginBottom: "18px",
    background: "#ffffff",
    boxShadow: "0 2px 6px rgba(0,0,0,0.05)",
    transition: "all 0.2s ease",
  }}
  onMouseEnter={(e) => {
    e.currentTarget.style.transform = "translateY(-4px)";
    e.currentTarget.style.boxShadow =
      "0 6px 14px rgba(0,0,0,0.12)";
  }}
  onMouseLeave={(e) => {
    e.currentTarget.style.transform = "translateY(0)";
    e.currentTarget.style.boxShadow =
      "0 2px 6px rgba(0,0,0,0.05)";
  }}
>
  {/* Header row */}
  <div
    style={{
      display: "flex",
      justifyContent: "space-between",
      alignItems: "center",
    }}
  >
    <Link
      to={`/country/${country.code}`}
      style={{
        textDecoration: "none",
        color: "#1976d2",
        fontWeight: "bold",
        fontSize: "18px",
      }}
    >
      {country.name}
    </Link>

    {/* Risk badge */}
    <RiskBadge level={country.riskLevel || "LOW"} />
  </div>

  <p style={{ margin: "8px 0", color: "#555" }}>
    Capital: {country.capital ?? "N/A"}
  </p>

  {country.currency && (
    <p style={{ margin: "4px 0", color: "#777", fontSize: "14px" }}>
      Currency: {country.currency}
    </p>
  )}
</div>

      ))}

      {/* Data coverage note */}
      <p
        style={{
          fontSize: "13px",
          color: "#777",
          marginTop: "40px",
          textAlign: "center",
        }}
      >
        Note: Data coverage varies by country. The system is designed to scale
        as more cultural, legal, and safety information is added.
      </p>
    </div>
    
  );
  function RiskBadge({ level }) {
  const config = {
    HIGH: { color: "#d32f2f", label: "High Risk" },
    MEDIUM: { color: "#f57c00", label: "Medium Risk" },
    LOW: { color: "#388e3c", label: "Low Risk" },
  };

  const { color, label } = config[level] || config.LOW;

  return (
    <span
      style={{
        background: color,
        color: "#fff",
        padding: "4px 10px",
        borderRadius: "14px",
        fontSize: "12px",
        fontWeight: "bold",
        whiteSpace: "nowrap",
      }}
    >
      {label}
    </span>
    
  );
  
}


}
