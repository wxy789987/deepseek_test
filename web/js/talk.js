// 初始化WebSocket（可选长连接）
const socket = new WebSocket('wss://your-api/ws/chat');

// 发送消息
document.getElementById('send-btn').addEventListener('click', async () => {
    const userInput = document.getElementById('user-input').value.trim();
    if (!userInput) return;

    // 显示用户消息
    appendMessage(userInput, 'user');

    try {
        // 调用后端API
        const response = await fetch('/api/chat', {
            method: 'POST',
            headers: { 'Content-Type': 'application/json' },
            body: JSON.stringify({ question: userInput })
        });

        const data = await response.json();
        appendMessage(data.answer, 'bot');
    } catch (error) {
        appendMessage('系统繁忙，请稍后再试', 'bot');
    }

    document.getElementById('user-input').value = '';
});

// 追加消息到界面
function appendMessage(content, type) {
    const history = document.getElementById('chat-history');
    const messageDiv = document.createElement('div');
    messageDiv.className = `message ${type}-message`;
    messageDiv.textContent = content;
    history.appendChild(messageDiv);
    history.scrollTop = history.scrollHeight; // 自动滚动到底部
}