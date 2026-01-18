export default function WarningBanner({ etiquette }) {
  const hasCritical = etiquette.some(e => e.severity >= 4);

  if (!hasCritical) return null;

  return (
    <div style={{ background: "#b71c1c", color: "white", padding: "12px" }}>
      ⚠️ Critical legal, safety, or cultural warnings exist for this country
    </div>
  );
}
