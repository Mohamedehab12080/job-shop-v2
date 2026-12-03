import React from "react";
import { act, fireEvent, render, screen, waitFor } from "@testing-library/react";
import { MemoryRouter, Route, Routes } from "react-router-dom";
import { Provider } from "react-redux";
import { applyMiddleware, combineReducers, legacy_createStore } from "redux";
import { thunk } from "redux-thunk";
import { authReducer } from "../../../store/Auth/Reducer";
import { ToastProvider } from "../../../context/ToastContext";
import AuthLandingPage from "../AuthLandingPage";
import { authApi, userApi } from "../../../api";

jest.mock("../../../api", () => {
  const actual = jest.requireActual("../../../api");
  return {
    ...actual,
    authApi: {
      signin: jest.fn(),
      signupJobSeeker: jest.fn(),
      signupCompany: jest.fn(),
    },
    userApi: {
      getCurrentUser: jest.fn(),
      findAllLocationValues: jest.fn().mockResolvedValue(["Cairo", "Alexandria"]),
    },
  };
});

function renderWithProviders(ui, initialRoute = "/signin") {
  const store = legacy_createStore(
    combineReducers({ auth: authReducer }),
    applyMiddleware(thunk)
  );
  return render(
    <Provider store={store}>
      <ToastProvider>
        <MemoryRouter initialEntries={[initialRoute]}>
          <Routes>
            <Route path="/signin" element={ui} />
            <Route path="/admin/catalog" element={<div>Admin Catalog View</div>} />
          </Routes>
        </MemoryRouter>
      </ToastProvider>
    </Provider>
  );
}

describe("AuthLandingPage", () => {
  beforeEach(() => {
    localStorage.clear();
    jest.clearAllMocks();
  });

  test("signs in admin user with OpenAPI AuthResponseVTO and navigates to role dashboard", async () => {
    authApi.signin.mockResolvedValue({
      token: "jwt-token-123",
      userId: 1,
      email: "admin@jobshop.local",
      userName: "admin",
      role: "ROLE_ADMIN",
      scopes: ["220001"],
    });
    userApi.getCurrentUser.mockResolvedValue({
      id: 1,
      userName: "admin",
      role: "ROLE_ADMIN",
    });

    renderWithProviders(<AuthLandingPage />);

    await act(async () => {
      fireEvent.change(screen.getByLabelText(/email address/i), {
        target: { value: "admin@jobshop.local" },
      });
      fireEvent.change(screen.getByLabelText("Password"), {
        target: { value: "Password123!" },
      });
      fireEvent.click(screen.getByRole("button", { name: /sign in/i }));
    });

    await waitFor(() => {
      expect(authApi.signin).toHaveBeenCalledWith({
        email: "admin@jobshop.local",
        password: "Password123!",
      });
    });

    await waitFor(() => {
      expect(screen.getByText("Admin Catalog View")).toBeInTheDocument();
    });
    expect(localStorage.getItem("jwt")).toBe("jwt-token-123");
  });
});
