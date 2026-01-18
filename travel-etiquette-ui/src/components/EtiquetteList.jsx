function getSeverityStyle(severity) {
  if (severity >= 4) {
    return {
      color: "#b71c1c",
      border: "#d32f2f",
      label: "Critical"
    };
  }
  if (severity === 3) {
    return {
      color: "#e65100",
      border: "#f57c00",
      label: "Important"
    };
  }
  return {
    color: "#1b5e20",
    border: "#388e3c",
    label: "Normal"
  };
}

export default function EtiquetteList({ items }) {
  if (!items || items.length === 0) {
    return <p>No information available.</p>;
  }

  return (
    <div>
      {items.map(item => {
        const style = getSeverityStyle(item.severity);

        return (
          <div
            key={item.id}
            style={{
              borderLeft: `6px solid ${style.border}`,
              padding: "12px",
              marginBottom: "12px",
              background: "#f9f9f9",
              borderRadius: "4px"
            }}
          >
            <h3 style={{ marginBottom: "4px" }}>{item.title}</h3>

            <p style={{ margin: "6px 0" }}>{item.description}</p>

            {item.doTips && (
              <p><b>Do:</b> {item.doTips}</p>
            )}

            {item.dontTips && (
              <p><b>Don’t:</b> {item.dontTips}</p>
            )}

            <p style={{ color: style.color, fontWeight: "bold" }}>
              Severity: {item.severity} ({style.label})
            </p>
          </div>
        );
      })}
    </div>
  );
}
