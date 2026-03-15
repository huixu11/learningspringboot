const skillsGrid = document.getElementById('skills-grid');
const issueForm = document.getElementById('issue-form');
const issuesList = document.getElementById('issues-list');
const formMessage = document.getElementById('form-message');

document.addEventListener('DOMContentLoaded', async () => {
    await Promise.all([loadSkills(), loadIssues()]);
    issueForm.addEventListener('submit', handleCreateIssue);
});

async function loadSkills() {
    const response = await fetch('/api/skills');
    const skills = await response.json();

    skillsGrid.innerHTML = skills.map((skill) => `
        <article class="skill-card">
            <h3>${escapeHtml(skill.name)}</h3>
            <p><strong>代码位置:</strong> ${escapeHtml(skill.whereUsed)}</p>
            <p><strong>为什么重要:</strong> ${escapeHtml(skill.whyItMatters)}</p>
        </article>
    `).join('');
}

async function loadIssues() {
    const response = await fetch('/api/issues');
    const issues = await response.json();

    if (issues.length === 0) {
        issuesList.innerHTML = '<p class="empty-state">当前没有问题记录。</p>';
        return;
    }

    issuesList.innerHTML = issues.map((issue) => `
        <article class="issue-card">
            <div class="issue-meta">
                <span class="status-pill ${issue.status === 'FIXED' ? 'fixed' : 'open'}">${issue.status}</span>
                <span>#${issue.id}</span>
                <span>${escapeHtml(issue.requester)}</span>
            </div>
            <h3>${escapeHtml(issue.title)}</h3>
            <p>${escapeHtml(issue.description)}</p>
            <p><strong>创建时间:</strong> ${formatDate(issue.createdAt)}</p>
            ${issue.status === 'OPEN'
                ? `<button type="button" data-id="${issue.id}" class="fix-button">标记为已修复</button>`
                : ''}
        </article>
    `).join('');

    document.querySelectorAll('.fix-button').forEach((button) => {
        button.addEventListener('click', async () => {
            await updateIssueStatus(button.dataset.id);
        });
    });
}

async function handleCreateIssue(event) {
    event.preventDefault();

    const payload = {
        title: issueForm.title.value.trim(),
        requester: issueForm.requester.value.trim(),
        description: issueForm.description.value.trim()
    };

    const response = await fetch('/api/issues', {
        method: 'POST',
        headers: {
            'Content-Type': 'application/json'
        },
        body: JSON.stringify(payload)
    });

    if (!response.ok) {
        showMessage('提交失败，请确认所有字段都已填写。', 'error');
        return;
    }

    issueForm.reset();
    showMessage('问题已写入后端，这就是一次完整的前后端交互。', 'success');
    await loadIssues();
}

async function updateIssueStatus(id) {
    const response = await fetch(`/api/issues/${id}/status`, {
        method: 'PATCH',
        headers: {
            'Content-Type': 'application/json'
        },
        body: JSON.stringify({status: 'FIXED'})
    });

    if (!response.ok) {
        showMessage('状态更新失败。', 'error');
        return;
    }

    showMessage(`问题 #${id} 已更新为 FIXED。`, 'success');
    await loadIssues();
}

function showMessage(message, type) {
    formMessage.textContent = message;
    formMessage.className = `form-message ${type}`;
}

function formatDate(value) {
    if (!value) {
        return 'N/A';
    }

    return new Date(value).toLocaleString('zh-CN', {
        year: 'numeric',
        month: '2-digit',
        day: '2-digit',
        hour: '2-digit',
        minute: '2-digit'
    });
}

function escapeHtml(value) {
    return value
        .replaceAll('&', '&amp;')
        .replaceAll('<', '&lt;')
        .replaceAll('>', '&gt;')
        .replaceAll('"', '&quot;')
        .replaceAll("'", '&#39;');
}

