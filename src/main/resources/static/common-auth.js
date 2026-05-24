// common-auth.js - 权限控制中心（完全不干扰数据请求版）
(function() {
    // 获取当前登录用户
    let currentUser = null;
    const userStr = localStorage.getItem('library_user');

    if (userStr) {
        try {
            currentUser = JSON.parse(userStr);
        } catch(e) {}
    }

    // 兼容旧格式
    if (!currentUser) {
        const username = localStorage.getItem('currentUser');
        const role = localStorage.getItem('userRole');
        const userId = localStorage.getItem('userId');
        if (username && role) {
            currentUser = { userId: userId || 1, username: username, role: role };
            localStorage.setItem('library_user', JSON.stringify(currentUser));
        }
    }

    // 未登录则跳转登录页（login.html 除外）
    const currentPage = window.location.pathname.split('/').pop();
    if (!currentUser && currentPage !== 'login.html') {
        window.location.href = 'login.html';
        return;
    }

    // 定义页面权限
    const pagePermissions = {
        'adminFineStat.html': 'ADMIN',
        'book.html': 'ADMIN',
        'category.html': 'ADMIN',
        'borrow.html': 'USER',
        'customerBook.html': 'USER',
        'index.html': 'USER',
        'mycenter.html': 'USER',
        'myFine.html': 'USER',
        'reserve.html': 'USER',
        'returnBook.html': 'USER',
        'waitReturn.html': 'USER',
        'login.html': 'PUBLIC'
    };

    // 权限检查（只做页面跳转，不干扰任何请求）
    if (currentUser && pagePermissions[currentPage] === 'ADMIN' && currentUser.role !== 'ADMIN') {
        alert('权限不足：此页面仅限管理员访问');
        window.location.href = 'mycenter.html';
        return;
    }

    // 挂载全局函数
    window.getCurrentUserId = function() {
        return currentUser ? (currentUser.userId || 1) : 1;
    };
    window.getCurrentRole = function() {
        return currentUser ? currentUser.role : 'USER';
    };
    window.isAdmin = function() {
        return currentUser && currentUser.role === 'ADMIN';
    };

    // 添加导航栏（延迟执行，不干扰页面初始化）
    if (currentPage !== 'login.html' && currentUser) {
        // 等待页面完全加载后再添加导航栏
        if (document.readyState === 'loading') {
            document.addEventListener('DOMContentLoaded', function() {
                setTimeout(addNavigationBar, 50);
            });
        } else {
            setTimeout(addNavigationBar, 50);
        }
    }

    function addNavigationBar() {
        if (document.getElementById('globalNavBar')) return;

        const roleText = currentUser.role === 'ADMIN' ? '👑 管理员' : '📖 普通用户';
        const bar = document.createElement('div');
        bar.id = 'globalNavBar';
        bar.style.cssText = 'background:#2c3e50;color:#fff;padding:8px 20px;font-size:14px;display:flex;justify-content:space-between;align-items:center;font-family:sans-serif;position:relative;z-index:9999;';

        // 导航链接（添加了借书和预约）
        let navLinks = `
            <a href="index.html" style="color:#fff;margin:0 10px;text-decoration:none;">🔍 检索</a>
            <a href="borrow.html" style="color:#fff;margin:0 10px;text-decoration:none;">📖 借书</a>
            <a href="reserve.html" style="color:#fff;margin:0 10px;text-decoration:none;">⏰ 预约</a>
            <a href="mycenter.html" style="color:#fff;margin:0 10px;text-decoration:none;">📖 个人中心</a>
            <a href="waitReturn.html" style="color:#fff;margin:0 10px;text-decoration:none;">📋 待还</a>
            <a href="myFine.html" style="color:#fff;margin:0 10px;text-decoration:none;">💰 我的罚金</a>
        `;

        if (currentUser.role === 'ADMIN') {
            navLinks += `<a href="book.html" style="color:#ffb347;margin:0 10px;text-decoration:none;">📚 管理</a>`;
            navLinks += `<a href="adminFineStat.html" style="color:#ffb347;margin:0 10px;text-decoration:none;">📊 罚金统计</a>`;
            navLinks += `<a href="category.html" style="color:#ffb347;margin:0 10px;text-decoration:none;">🏷️ 分类管理</a>`;
        }

        bar.innerHTML = `
            <span>📚 ${escapeHtml(currentUser.username)} (${roleText})</span>
            <div>
                ${navLinks}
                <span id="globalLogoutBtn" style="background:#e74c3c;padding:4px 12px;border-radius:20px;cursor:pointer;margin-left:10px;">退出</span>
            </div>
        `;

        if (document.body.firstChild) {
            document.body.insertBefore(bar, document.body.firstChild);
        } else {
            document.body.appendChild(bar);
        }

        document.getElementById('globalLogoutBtn')?.addEventListener('click', () => {
            localStorage.clear();
            window.location.href = 'login.html';
        });
    }

    function escapeHtml(str) {
        if (!str) return '';
        return str.replace(/[&<>]/g, function(m) {
            if (m === '&') return '&amp;';
            if (m === '<') return '&lt;';
            if (m === '>') return '&gt;';
            return m;
        });
    }
})();