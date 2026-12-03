import { notificationApi } from "../../api/notificationApi";

export const FETCH_NOTIFICATIONS_REQUEST = "FETCH_NOTIFICATIONS_REQUEST";
export const FETCH_NOTIFICATIONS_SUCCESS = "FETCH_NOTIFICATIONS_SUCCESS";
export const FETCH_NOTIFICATIONS_FAILURE = "FETCH_NOTIFICATIONS_FAILURE";
export const MARK_NOTIFICATION_READ_SUCCESS = "MARK_NOTIFICATION_READ_SUCCESS";
export const MARK_ALL_NOTIFICATIONS_READ_SUCCESS = "MARK_ALL_NOTIFICATIONS_READ_SUCCESS";

const initialState = {
  items: [],
  unreadCount: 0,
  totalCount: 0,
  loading: false,
  error: null,
};

export function notificationReducer(state = initialState, action) {
  switch (action.type) {
    case FETCH_NOTIFICATIONS_REQUEST:
      return { ...state, loading: true, error: null };
    case FETCH_NOTIFICATIONS_SUCCESS:
      return {
        ...state,
        loading: false,
        items: action.payload?.notifications || [],
        unreadCount: action.payload?.unreadCount ?? 0,
        totalCount: action.payload?.totalCount ?? 0,
      };
    case FETCH_NOTIFICATIONS_FAILURE:
      return { ...state, loading: false, error: action.payload };
    case MARK_NOTIFICATION_READ_SUCCESS: {
      const updated = action.payload;
      let decremented = false;
      const items = state.items.map((item) => {
        if (item.id === updated?.id) {
          if (!item.isRead) decremented = true;
          return { ...item, ...updated, isRead: true };
        }
        return item;
      });
      return {
        ...state,
        items,
        unreadCount: decremented ? Math.max(0, state.unreadCount - 1) : state.unreadCount,
      };
    }
    case MARK_ALL_NOTIFICATIONS_READ_SUCCESS:
      return {
        ...state,
        items: state.items.map((item) => ({ ...item, isRead: true })),
        unreadCount: 0,
      };
    default:
      return state;
  }
}

export const fetchNotifications =
  ({ unreadOnly = false, page = 0, size = 20 } = {}) =>
  async (dispatch) => {
    dispatch({ type: FETCH_NOTIFICATIONS_REQUEST });
    try {
      const data = await notificationApi.getNotifications({ unreadOnly, page, size });
      dispatch({ type: FETCH_NOTIFICATIONS_SUCCESS, payload: data });
      return { ok: true, data };
    } catch (error) {
      dispatch({ type: FETCH_NOTIFICATIONS_FAILURE, payload: error });
      return { ok: false, error };
    }
  };

export const markNotificationRead = (notificationId) => async (dispatch) => {
  try {
    const data = await notificationApi.markAsRead(notificationId);
    dispatch({ type: MARK_NOTIFICATION_READ_SUCCESS, payload: data });
    return { ok: true, data };
  } catch (error) {
    return { ok: false, error };
  }
};

export const markAllNotificationsRead = () => async (dispatch) => {
  try {
    const data = await notificationApi.markAllAsRead();
    dispatch({ type: MARK_ALL_NOTIFICATIONS_READ_SUCCESS, payload: data });
    return { ok: true, data };
  } catch (error) {
    return { ok: false, error };
  }
};
