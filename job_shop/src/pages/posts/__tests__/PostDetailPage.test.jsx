import React from "react";
import { render, screen, waitFor } from "@testing-library/react";
import { MemoryRouter, Route, Routes } from "react-router-dom";
import { Provider } from "react-redux";
import { applyMiddleware, combineReducers, legacy_createStore } from "redux";
import { thunk } from "redux-thunk";
import { authReducer } from "../../../store/Auth/Reducer";
import { ToastProvider } from "../../../context/ToastContext";
import PostDetailPage from "../PostDetailPage";
import { applicationApi, jobSeekerApi, postApi } from "../../../api";

jest.mock("../../../api", () => {
  const actual = jest.requireActual("../../../api");
  return {
    ...actual,
    postApi: {
      getPostById: jest.fn(),
    },
    applicationApi: {
      checkEligibility: jest.fn(),
      submitApplication: jest.fn(),
    },
    jobSeekerApi: {
      getJobSeekerCvs: jest.fn(),
    },
  };
});

describe("PostDetailPage Eligibility Gate", () => {
  test("blocks submission when compatibility ratio is below 50% and displays remained skills", async () => {
    const store = legacy_createStore(
      combineReducers({ auth: authReducer }),
      { auth: { role: "ROLE_JOB_SEEKER", token: "t" } },
      applyMiddleware(thunk)
    );

    postApi.getPostById.mockResolvedValue({
      id: 42,
      title: "Senior Java Backend Engineer",
      companyName: "TechCorp",
      location: "Cairo",
      employmentType: "FULL_TIME",
      skills: [{ id: 1, title: "Java" }, { id: 2, title: "Kubernetes" }],
    });
    applicationApi.checkEligibility.mockResolvedValue({
      postId: 42,
      jobSeekerId: 7,
      alreadyApplied: false,
      eligible: false,
      requiredMinRatio: 0.5,
      matchPercentage: 33,
      matchedSkills: ["Java"],
      remainedSkills: ["Kubernetes", "Docker"],
      matchedQualifications: [],
      remainedQualifications: [],
    });
    jobSeekerApi.getJobSeekerCvs.mockResolvedValue([
      { id: 10, fileName: "resume.pdf", fileFid: "24032612030001" },
    ]);

    render(
      <Provider store={store}>
        <ToastProvider>
          <MemoryRouter initialEntries={["/posts/42"]}>
            <Routes>
              <Route path="/posts/:postId" element={<PostDetailPage />} />
            </Routes>
          </MemoryRouter>
        </ToastProvider>
      </Provider>
    );

    await waitFor(() => {
      expect(screen.getByText("Senior Java Backend Engineer")).toBeInTheDocument();
    });

    expect(screen.getByText(/33% — Below 50% Gate/i)).toBeInTheDocument();
    expect(screen.getAllByText("Kubernetes").length).toBeGreaterThanOrEqual(2);
    expect(screen.getByText("Docker")).toBeInTheDocument();
    expect(screen.getByRole("button", { name: /submit application/i })).toBeDisabled();
  });
});
