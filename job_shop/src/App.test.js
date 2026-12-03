import React from "react";
import { render, screen } from "@testing-library/react";
import { MemoryRouter, Route, Routes } from "react-router-dom";
import ProtectedRoute from "./components/routing/ProtectedRoute";
import { ROLES } from "./utils/rbac";

describe("ProtectedRoute", () => {
  test("redirects unauthenticated users to /signin", () => {
    render(
      <MemoryRouter initialEntries={["/protected"]}>
        <Routes>
          <Route path="/signin" element={<div>Sign In Page</div>} />
          <Route
            path="/protected"
            element={
              <ProtectedRoute isAuthenticated={false}>
                <div>Secret</div>
              </ProtectedRoute>
            }
          />
        </Routes>
      </MemoryRouter>
    );

    expect(screen.getByText("Sign In Page")).toBeInTheDocument();
  });

  test("renders children when authenticated and role matches", () => {
    render(
      <MemoryRouter initialEntries={["/company/dashboard"]}>
        <Routes>
          <Route
            path="/company/dashboard"
            element={
              <ProtectedRoute
                isAuthenticated
                role={ROLES.COMPANY_ADMIN}
                allowedRoles={[ROLES.COMPANY_ADMIN]}
              >
                <div>Company Workspace</div>
              </ProtectedRoute>
            }
          />
        </Routes>
      </MemoryRouter>
    );

    expect(screen.getByText("Company Workspace")).toBeInTheDocument();
  });

  test("redirects unauthorized roles to their role landing page", () => {
    render(
      <MemoryRouter initialEntries={["/admin/catalog"]}>
        <Routes>
          <Route path="/employer/workspace" element={<div>Employer Landing</div>} />
          <Route
            path="/admin/catalog"
            element={
              <ProtectedRoute
                isAuthenticated
                role={ROLES.EMPLOYER}
                allowedRoles={[ROLES.ADMIN]}
              >
                <div>Admin Catalog</div>
              </ProtectedRoute>
            }
          />
        </Routes>
      </MemoryRouter>
    );

    expect(screen.getByText("Employer Landing")).toBeInTheDocument();
  });
});
