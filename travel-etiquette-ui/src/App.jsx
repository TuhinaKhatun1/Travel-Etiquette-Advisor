import { BrowserRouter, Routes, Route } from "react-router-dom";
import Countries from "./pages/Countries";
import CountryDetail from "./pages/CountryDetail";

export default function App() {
  return (
    <BrowserRouter>
      <div
        style={{
          width: "100%",
          maxWidth: "900px",
          padding: "40px 20px",
        }}
      >
        <Routes>
          <Route path="/" element={<Countries />} />
          <Route path="/country/:code" element={<CountryDetail />} />
        </Routes>
      </div>
    </BrowserRouter>
  );
}
