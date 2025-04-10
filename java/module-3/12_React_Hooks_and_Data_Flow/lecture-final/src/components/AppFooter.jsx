export default function AppFooter() {
  return (
    <footer id="app-footer">
      <div>&copy; {new Date().getFullYear()} Example, Inc.</div>
      <div>
        <a href="/about.html">About</a>
        &nbsp;|&nbsp;
        <a href="mailto:support@example.com">Contact Us</a>
      </div>
    </footer>
  );
}
