/** @type {import('tailwindcss').Config} */
module.exports = {
  content: ["./src/main/resources/**/*.{html,js}",
    "./src/main/resources/static/**/*.{html,js}",
  ], // adjust paths as needed
  
  theme: {
    extend: {},
  },
  plugins: [],
  darkMode:"media",
}

// // tailwind.config.mjs
// export default {
//   darkMode: "class",   // force class strategy
//   content: [
//     "./src/main/resources/**/*.html",
//     "./src/main/resources/**/*.js",
//   ],
//   theme: {
//     extend: {},
//   },
//   plugins: [],
// };
