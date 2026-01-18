import { useParams } from "react-router-dom";
import { useEffect, useState } from "react";
import { api } from "../api/api";
import EtiquetteList from "../components/EtiquetteList";
import WarningBanner from "../components/WarningBanner";
import SeverityLegend from "../components/SeverityLegend";

const TABS = [
  { label: "Etiquette", category: "GREETING" },
  { label: "Gestures", category: "GESTURES" },
  { label: "Rules & Laws", category: "LAWS_RULES" },
  { label: "Warnings", category: "SAFETY_WARNING" },
];

export default function CountryDetail() {
  const { code } = useParams();

  const [country, setCountry] = useState(null);
  const [items, setItems] = useState([]);
  const [activeTab, setActiveTab] = useState(TABS[0]);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState(null);

  // Fetch country info
  useEffect(() => {
    api
      .get(`/countries/${code}`)
      .then((res) => setCountry(res.data))
      .catch(() => setCountry(null));
  }, [code]);

  // Fetch etiquette data
  useEffect(() => {
    setLoading(true);
    setError(null);

    api
      .get(
        `/etiquette?countryCode=${code}&category=${activeTab.category}&sort=severity`
      )
      .then((res) => {
        setItems(Array.isArray(res.data) ? res.data : []);
        setLoading(false);
      })
      .catch((err) => {
        console.error("Etiquette fetch failed:", err);
        setError("Failed to load etiquette information");
        setLoading(false);
      });
  }, [code, activeTab]);

  return (
    <div>
      {/* Country Header */}
      <div style={{ marginBottom: "24px" }}>
        <h1 style={{ marginBottom: "8px" }}>
          {country?.name ?? `Country: ${code}`}
        </h1>

        {country && (
          <>
            <p style={{ margin: "4px 0", color: "#555" }}>
              Capital: {country.capital ?? "N/A"}
            </p>
            <p style={{ margin: "4px 0", color: "#555" }}>
              Currency: {country.currency ?? "N/A"}
            </p>
            <p style={{ margin: "4px 0", color: "#555" }}>
              Language: {country.language ?? "N/A"}
            </p>
          </>
        )}
      </div>
      <p
  style={{
    maxWidth: "720px",
    color: "#555",
    marginBottom: "20px",
  }}
>
  The information below highlights important cultural practices,
  gestures, legal rules, and safety warnings for travelers visiting
  <b> {country?.name}</b>.  
  Items are sorted by severity so critical risks appear first.
</p>


      {/* Tabs */}
      <div
        style={{
          display: "flex",
          gap: "10px",
          marginBottom: "20px",
          flexWrap: "wrap",
        }}
      >
        {TABS.map((tab) => (
          <button
            key={tab.label}
            onClick={() => setActiveTab(tab)}
            style={{
              padding: "8px 14px",
              borderRadius: "6px",
              border: "1px solid #1976d2",
              background:
                activeTab.label === tab.label ? "#1976d2" : "white",
              color:
                activeTab.label === tab.label ? "white" : "#1976d2",
              cursor: "pointer",
            }}
          >
            {tab.label}
          </button>
        ))}
      </div>

      {/* Critical Warning Banner */}
      <WarningBanner etiquette={items} />

      {/* Content */}
      {loading && <p>Loading information...</p>}
      {error && <p style={{ color: "red" }}>{error}</p>}
      {!loading && !error && <EtiquetteList items={items} />}
    </div>
  );
}
