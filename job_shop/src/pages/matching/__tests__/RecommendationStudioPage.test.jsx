import React from "react";
import { fireEvent, render, screen, waitFor } from "@testing-library/react";
import { MemoryRouter } from "react-router-dom";
import { ToastProvider } from "../../../context/ToastContext";
import RecommendationStudioPage from "../RecommendationStudioPage";
import { catalogApi, jobSeekerApi, matchingApi } from "../../../api";

jest.mock("../../../api", () => {
  const actual = jest.requireActual("../../../api");
  return {
    ...actual,
    catalogApi: {
      getSkills: jest.fn(),
    },
    jobSeekerApi: {
      getMySkillsAndQualifications: jest.fn(),
    },
    matchingApi: {
      recommendBySkills: jest.fn(),
    },
  };
});

describe("RecommendationStudioPage", () => {
  test("preloads seeker skills and displays Hybrid AI predictions and matched posts", async () => {
    catalogApi.getSkills.mockResolvedValue([
      { id: 1, title: { titleEn: "Java" } },
      { id: 2, title: { titleEn: "Spring Boot" } },
    ]);
    jobSeekerApi.getMySkillsAndQualifications.mockResolvedValue({
      skills: [{ skillId: 1, skillTitleEn: "Java" }],
    });
    matchingApi.recommendBySkills.mockResolvedValue({
      fallbackUsed: false,
      rfPredictedTitles: ["Backend Java Engineer"],
      recommendedCareers: [
        {
          jobTitle: "Backend Java Engineer",
          hybridScore: 0.88,
          skillCoverage: 0.5,
          similarityScore: 0.9,
          matchedSkills: ["Java"],
          missingSkills: ["Spring Boot"],
        },
      ],
      recommendedPosts: [
        {
          postId: 101,
          title: "Java Microservices Developer",
          companyName: "CloudWorks",
          location: "Remote",
          eligible: true,
          matchPercentage: 85,
        },
      ],
    });

    render(
      <ToastProvider>
        <MemoryRouter>
          <RecommendationStudioPage />
        </MemoryRouter>
      </ToastProvider>
    );

    const runBtn = await screen.findByRole("button", {
      name: /generate hybrid recommendations/i,
    });
    await waitFor(() => expect(runBtn).not.toBeDisabled());
    fireEvent.click(runBtn);

    await waitFor(() => {
      expect(matchingApi.recommendBySkills).toHaveBeenCalled();
    });
    expect(await screen.findByText("Java Microservices Developer")).toBeInTheDocument();
    expect(screen.getAllByText("Backend Java Engineer").length).toBeGreaterThanOrEqual(1);
    expect(screen.getByText(/85% Match/i)).toBeInTheDocument();
  });
});
