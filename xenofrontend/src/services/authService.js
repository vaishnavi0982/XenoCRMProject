const API_BASE_URL = "http://localhost:8080";

export const loginWithGoogle = () => {
  // Redirect to backend OAuth2 Google endpoint
  window.location.href = `${API_BASE_URL}/oauth2/authorization/google`;
};

export const getCurrentUser = async () => {
  try {
    const response = await fetch(`${API_BASE_URL}/api/auth/me`, {
      credentials: "include", // include cookies (session)
    });
    return await response.json();
  } catch (err) {
    console.error("Error fetching user:", err);
    return { authenticated: false };
  }
};

export const logout = async () => {
  try {
    // Invalidate backend session
    await fetch(`${API_BASE_URL}/logout`, { credentials: "include" });
  } catch (err) {
    console.error("Logout error:", err);
  } finally {
    // Redirect to login page
    window.location.href = "/login";
  }
};
