import React, { useEffect } from "react";
import { loginWithGoogle, getCurrentUser } from "../services/authService";

const LoginPage = () => {

  useEffect(() => {
    // If already logged in, redirect to CRM
    getCurrentUser().then((data) => {
      if (data.authenticated) {
        window.location.href = "/customers";
      }
    });
  }, []);

  const handleLogin = () => {
    loginWithGoogle();
  };

  return (
    <div style={{ textAlign: "center", marginTop: "50px" }}>
      <h2>Sign in to CRM</h2>
      <button onClick={handleLogin} style={{ padding: "10px 20px", fontSize: "16px" }}>
        Sign in with Google
      </button>
    </div>
  );
};

export default LoginPage;
