import { BrowserRouter as Router, Routes, Route, Link, Navigate } from "react-router-dom";
import { useEffect, useState } from "react";
import CustomersPage from "./pages/CustomersPage";
import OrdersPage from "./pages/OrdersPage";
import CampaignsPage from "./pages/CampaignsPage";
import SegmentsPage from "./pages/SegmentsPage";
import LoginPage from "./pages/LoginPage";
import { getCurrentUser, logout } from "./services/authService";

function App() {
  const [user, setUser] = useState(null);
  const [loading, setLoading] = useState(true);

  useEffect(() => {
    getCurrentUser()
      .then((data) => {
        if (data.authenticated) setUser(data);
      })
      .finally(() => setLoading(false));
  }, []);

  if (loading) return <p>Loading...</p>;

  return (
    <Router>
      {user ? (
        <div>
          {/* Navbar */}
          <nav style={{ padding: "1rem", background: "#f5f5f5" }}>
            <Link to="/customers" style={{ marginRight: "1rem" }}>Customers</Link>
            <Link to="/orders" style={{ marginRight: "1rem" }}>Orders</Link>
            <Link to="/campaigns" style={{ marginRight: "1rem" }}>Campaigns</Link>
            <Link to="/segments" style={{ marginRight: "1rem" }}>Segments</Link>
            <span style={{ marginLeft: "2rem" }}>Hi {user.name}</span>
            <button
              onClick={() => logout().then(() => setUser(null))}
              style={{ marginLeft: "1rem" }}
            >
              Logout
            </button>
          </nav>

          {/* Protected Routes */}
          <Routes>
            <Route path="/customers" element={<CustomersPage />} />
            <Route path="/orders" element={<OrdersPage />} />
            <Route path="/campaigns" element={<CampaignsPage />} />
            <Route path="/segments" element={<SegmentsPage />} />
            <Route path="*" element={<Navigate to="/customers" />} />
          </Routes>
        </div>
      ) : (
        <Routes>
          <Route path="/login" element={<LoginPage />} />
          <Route path="*" element={<Navigate to="/login" />} />
        </Routes>
      )}
    </Router>
  );
}

export default App;
