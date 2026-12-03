import { applyMiddleware, combineReducers, legacy_createStore } from "redux";
import { thunk } from "redux-thunk";
import { authReducer } from "./Auth/Reducer";
import { postReducer } from "./Post/Reducer";
import { companyReducer } from "./company/Reducer";
import { skillReducer } from "./skills/Reducer";
import { qualReducer } from "./qualifications/Reducer";
import { employerReducer } from "./company/Employer/Reducer";
import { jobSeekerReducer } from "./JobSeeker/Reducer";
import { fieldsReducer } from "./fields/Reducer";
import { locationsReducer } from "./location/Reducer";
import { recommedReducer } from "./Post/recommededPost/Reducer";
import { searchReducer } from "./Search/Reducer";
import { jobReducer } from "./Jobs/Reducer";
import { notificationReducer } from "./notification/notificationSlice";

const rootReducers = combineReducers({
  auth: authReducer,
  notifications: notificationReducer,
  post: postReducer,
  comp: companyReducer,
  skills: skillReducer,
  quals: qualReducer,
  emp: employerReducer,
  jobSeeker: jobSeekerReducer,
  fieldReducer: fieldsReducer,
  locationReducer: locationsReducer,
  recommedRed: recommedReducer,
  searchRed: searchReducer,
  jobRed: jobReducer,
});

export const store = legacy_createStore(rootReducers, applyMiddleware(thunk));
