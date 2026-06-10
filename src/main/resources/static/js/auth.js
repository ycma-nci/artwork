function getUserId() {
  return localStorage.getItem('userId');
}

function getUsername() {
  return localStorage.getItem('username');
}

function isLoggedIn() {
  return !!getUserId();
}

function setAuth(userId, username) {
  localStorage.setItem('userId', userId);
  localStorage.setItem('username', username);
}

function clearAuth() {
  localStorage.removeItem('userId');
  localStorage.removeItem('username');
}

function logout() {
  clearAuth();
  window.location.href = '/';
}

function renderNav() {
  const nav = document.getElementById('nav-placeholder');
  if (!nav) return;
  const loggedIn = isLoggedIn();
  const username = getUsername();
  nav.innerHTML = `
    <div class="nav-inner">
      <a href="/" class="nav-brand">Artwork</a>
      <div class="nav-links">
        <a href="/">首页</a>
        ${loggedIn ? `
          <a href="/board.html">画板</a>
          <a href="/my-works.html">我的作品</a>
          <span class="nav-user">${username}</span>
          <a href="#" onclick="logout()" class="btn-outline btn-sm">退出</a>
        ` : `
          <a href="/login.html" class="btn-outline btn-sm">登录</a>
          <a href="/register.html" class="btn-primary btn-sm">注册</a>
        `}
      </div>
    </div>
  `;
}

  function renderFooter() {
    const el = document.getElementById('footer-placeholder');
    if (!el) return;
    el.innerHTML = '<footer class="footer"><div class="footer-inner">&copy; 2026 ArtWork. All rights reserved.</div></footer>';
  }

  document.addEventListener('DOMContentLoaded', () => {
    renderNav();
    renderFooter();
  });
