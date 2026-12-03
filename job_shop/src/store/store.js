import { applyMiddleware, combineReducers, legacy_createStore } from "redux";
import { thunk } from "redux-thunk";
import { authReducer } from "./Auth/Reducer";
import { notificationReducer } from "./notification/notificationSlice";

const rootReducers = combineReducers({
  auth: authReducer,
  notifications: notificationReducer,
});

export const store = legacy_createStore(rootReducers, applyMiddleware(thunk));
