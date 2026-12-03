import React from "react";
import { fireEvent, render, screen, waitFor } from "@testing-library/react";
import { MemoryRouter } from "react-router-dom";
import { Provider } from "react-redux";
import { applyMiddleware, combineReducers, legacy_createStore } from "redux";
import { thunk } from "redux-thunk";
import { notificationReducer } from "../../../store/notification/notificationSlice";
import NotificationsPage from "../NotificationsPage";
import { notificationApi } from "../../../api/notificationApi";

jest.mock("../../../api/notificationApi", () => ({
  notificationApi: {
    getNotifications: jest.fn(),
    markAsRead: jest.fn(),
    markAllAsRead: jest.fn(),
  },
}));

describe("NotificationsPage", () => {
  test("renders notifications and marks all read cleanly", async () => {
    const store = legacy_createStore(
      combineReducers({ notifications: notificationReducer }),
      applyMiddleware(thunk)
    );

    notificationApi.getNotifications.mockResolvedValue({
      unreadCount: 1,
      totalCount: 1,
      notifications: [
        {
          id: 99,
          title: "Application Accepted",
          message: "TechCorp accepted your application.",
          targetUrl: "/applications",
          isRead: false,
          createdOn: "2026-12-03T18:00:00Z",
        },
      ],
    });
    notificationApi.markAllAsRead.mockResolvedValue({ status: "OK", updatedCount: 1 });

    render(
      <Provider store={store}>
        <MemoryRouter>
          <NotificationsPage />
        </MemoryRouter>
      </Provider>
    );

    await waitFor(() => {
      expect(screen.getByText("Application Accepted")).toBeInTheDocument();
    });
    expect(screen.getByText("New")).toBeInTheDocument();

    fireEvent.click(screen.getByRole("button", { name: /mark all read/i }));

    await waitFor(() => {
      expect(notificationApi.markAllAsRead).toHaveBeenCalled();
    });
    await waitFor(() => {
      expect(screen.queryByText("New")).not.toBeInTheDocument();
    });
  });
});
