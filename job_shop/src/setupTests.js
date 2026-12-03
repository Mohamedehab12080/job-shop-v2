import "@testing-library/jest-dom";

// Avoid parsing 2,100+ barrel modules in @mui/icons-material during Jest unit/integration runs.
jest.mock("@mui/icons-material", () => {
  const React = require("react");
  return new Proxy(
    {},
    {
      get: (_target, prop) => {
        if (prop === "__esModule") return true;
        return function MockMuiIcon(props) {
          return React.createElement("span", {
            "aria-hidden": "true",
            "data-icon": String(prop),
            className: props?.className,
          });
        };
      },
    }
  );
});
