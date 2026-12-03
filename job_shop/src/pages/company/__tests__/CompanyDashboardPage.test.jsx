import React from "react";
import { render, screen, waitFor } from "@testing-library/react";
import { MemoryRouter } from "react-router-dom";
import { Provider } from "react-redux";
import { applyMiddleware, combineReducers, legacy_createStore } from "redux";
import { thunk } from "redux-thunk";
import { authReducer } from "../../../store/Auth/Reducer";
import { ToastProvider } from "../../../context/ToastContext";
import CompanyDashboardPage from "../CompanyDashboardPage";
import { catalogApi, companyApi } from "../../../api";

jest.mock("../../../api", () => {
  const actual = jest.requireActual("../../../api");
  return {
    ...actual,
    companyApi: {
      getMyCompany: jest.fn(),
      getCompanyFields: jest.fn(),
      getCompanyEmployers: jest.fn(),
    },
    catalogApi: {
      getFields: jest.fn(),
      getSkills: jest.fn(),
      getQualifications: jest.fn(),
      getJobTemplates: jest.fn(),
    },
  };
});

describe("CompanyDashboardPage", () => {
  test("renders company profile, fields, employers counts, and Publish Job Post CTA", async () => {
    const store = legacy_createStore(
      combineReducers({ auth: authReducer }),
      { auth: { role: "ROLE_COMPANY_ADMIN", token: "t" } },
      applyMiddleware(thunk)
    );

    companyApi.getMyCompany.mockResolvedValue({
      id: 12,
      companyName: "NovaSystems",
      industry: "Software",
      description: "Cloud engineering team",
    });
    companyApi.getCompanyFields.mockResolvedValue([
      { id: 30, fieldId: 5, fieldTitle: "Backend Engineering", skills: [{ skillId: 1, title: "Java" }] },
    ]);
    companyApi.getCompanyEmployers.mockResolvedValue([
      { id: 77, userName: "hr_lead", email: "hr@nova.io", title: "Lead Recruiter", assignedFields: [] },
    ]);
    catalogApi.getFields.mockResolvedValue([]);
    catalogApi.getSkills.mockResolvedValue([]);
    catalogApi.getQualifications.mockResolvedValue([]);
    catalogApi.getJobTemplates.mockResolvedValue([]);

    render(
      <Provider store={store}>
        <ToastProvider>
          <MemoryRouter>
            <CompanyDashboardPage />
          </MemoryRouter>
        </ToastProvider>
      </Provider>
    );

    await waitFor(() => {
      expect(screen.getByText("NovaSystems")).toBeInTheDocument();
    });
    expect(screen.getByRole("button", { name: /publish job post/i })).toBeInTheDocument();
    expect(screen.getByRole("tab", { name: /fields & templates \(1\)/i })).toBeInTheDocument();
    expect(screen.getByRole("tab", { name: /employers \(1\)/i })).toBeInTheDocument();
  });
});
