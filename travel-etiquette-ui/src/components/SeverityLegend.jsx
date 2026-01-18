export default function SeverityLegend() {
  return (
    <div
      style={{
        marginBottom: "20px",
        padding: "12px",
        border: "1px solid #ddd",
        borderRadius: "6px",
        background: "#fafafa",
      }}
    >
      <h4 style={{ marginTop: 0, marginBottom: "10px" }}>
        Severity Levels
      </h4>

      <div style={{ display: "flex", flexDirection: "column", gap: "6px" }}>
        <LegendItem color="#d32f2f" text="5 – Critical (Severe legal or safety risk)" />
        <LegendItem color="#f57c00" text="4 – High (Strongly advised to follow)" />
        <LegendItem color="#fbc02d" text="3 – Moderate (Important cultural norm)" />
        <LegendItem color="#388e3c" text="1–2 – Low (General etiquette guidance)" />
      </div>
    </div>
  );
}

function LegendItem({ color, text }) {
  return (
    <div style={{ display: "flex", alignItems: "center", gap: "8px" }}>
      <div
        style={{
          width: "14px",
          height: "14px",
          background: color,
          borderRadius: "3px",
        }}
      />
      <span style={{ fontSize: "14px", color: "#333" }}>{text}</span>
    </div>
  );
}
