<template>
  <div class="comment-item">
    <div class="comment-inner">
      <div class="comment-avatar">
        <img :src="`https://api.dicebear.com/7.x/initials/svg?seed=${comment.nickname}`" :alt="comment.nickname" />
      </div>
      <div class="comment-body">
        <div class="comment-header">
          <span class="comment-nickname">{{ comment.nickname }}</span>
          <span class="comment-date">{{ formatDate(comment.createdAt) }}</span>
        </div>
        <div class="comment-content markdown-body" v-html="renderContent"></div>
        <div class="comment-actions">
          <button class="action-btn" @click="replyOpen = !replyOpen">
            <svg width="12" height="12" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><polyline points="9 14 4 9 9 4"/><path d="M20 20v-7a4 4 0 0 0-4-4H4"/></svg>
            回复
          </button>
        </div>
        <!-- Reply form -->
        <div v-if="replyOpen" class="reply-form">
          <textarea v-model="replyContent" :placeholder="`回复 @${comment.nickname}...`" rows="2" class="comment-textarea"></textarea>
          <div class="reply-actions">
            <input v-model="replyNickname" placeholder="昵称" class="comment-input" />
            <button class="btn btn-amber btn-sm" @click="submitReply">发送</button>
          </div>
        </div>
        <!-- Children -->
        <div v-if="comment.children && comment.children.length" class="comment-children">
          <CommentItem
            v-for="child in comment.children"
            :key="child.id"
            :comment="child"
            :articleId="articleId"
          />
        </div>
      </div>
    </div>
  </div>
</template>

<script>
import MarkdownIt from 'markdown-it'
import dayjs from 'dayjs'
import { postComment } from '@/api'

const md = new MarkdownIt()

export default {
  name: 'CommentItem',
  props: {
    comment: { type: Object, required: true },
    articleId: { type: [Number, String], required: true }
  },
  data() {
    return {
      replyOpen: false,
      replyContent: '',
      replyNickname: ''
    }
  },
  computed: {
    renderedContent() {
      return md.render(this.comment.content || '')
    }
  },
  methods: {
    formatDate(date) {
      return dayjs(date).format('YYYY-MM-DD HH:mm')
    },
    async submitReply() {
      if (!this.replyContent.trim()) return
      try {
        await postComment({
          articleId: this.articleId,
          parentId: this.comment.id,
          content: this.replyContent,
          nickname: this.replyNickname || '匿名'
        })
        this.$emit('reply-success')
        this.replyContent = ''
        this.replyOpen = false
      } catch (e) {
        this.$message.error('回复失败')
      }
    }
  }
}
</script>

<style lang="scss" scoped>
.comment-inner {
  display: flex;
  gap: 14px;
  padding: 16px 0;
  border-bottom: 1px solid rgba(255,255,255,0.03);
}

.comment-avatar {
  width: 36px;
  height: 36px;
  border-radius: 50%;
  overflow: hidden;
  flex-shrink: 0;
  border: 1px solid var(--border-color);

  img { width: 100%; height: 100%; object-fit: cover; }
}

.comment-body { flex: 1; min-width: 0; }

.comment-header {
  display: flex;
  align-items: center;
  gap: 10px;
  margin-bottom: 8px;
}

.comment-nickname {
  font-family: var(--font-sans);
  font-size: 14px;
  font-weight: 600;
  color: var(--text-primary);
}

.comment-date {
  font-family: var(--font-sans);
  font-size: 12px;
  color: var(--text-muted);
}

.comment-content {
  font-size: 14px;
  line-height: 1.7;
  margin-bottom: 8px;
  ::v-deep p { margin: 0 0 4px; }
}

.comment-actions {
  display: flex;
  gap: 8px;
}

.action-btn {
  display: inline-flex;
  align-items: center;
  gap: 4px;
  font-family: var(--font-sans);
  font-size: 12px;
  color: var(--text-muted);
  background: none;
  border: none;
  cursor: pointer;
  padding: 2px 6px;
  border-radius: 4px;
  transition: all var(--transition-fast);
  &:hover { color: var(--accent-amber); background: var(--accent-amber-dim); }
}

.reply-form {
  margin-top: 12px;
  padding: 12px;
  background: rgba(255,255,255,0.02);
  border-radius: var(--radius-sm);
  border: 1px solid var(--border-color);
}

.comment-textarea {
  width: 100%;
  background: var(--bg-primary);
  border: 1px solid var(--border-color);
  border-radius: var(--radius-sm);
  padding: 8px 12px;
  font-family: var(--font-mono);
  font-size: 13px;
  color: var(--text-primary);
  resize: vertical;
  outline: none;
  &:focus { border-color: rgba(240, 165, 0, 0.4); }
  &::placeholder { color: var(--text-muted); }
}

.reply-actions {
  display: flex;
  gap: 8px;
  margin-top: 8px;
  align-items: center;
}

.comment-input {
  background: var(--bg-primary);
  border: 1px solid var(--border-color);
  border-radius: var(--radius-sm);
  padding: 6px 12px;
  font-family: var(--font-sans);
  font-size: 13px;
  color: var(--text-primary);
  outline: none;
  flex: 1;
  &:focus { border-color: rgba(240, 165, 0, 0.4); }
  &::placeholder { color: var(--text-muted); }
}

.btn-sm {
  padding: 6px 16px;
  font-size: 13px;
}

.comment-children {
  margin-top: 8px;
  padding-left: 20px;
  border-left: 2px solid var(--border-color);
}
</style>
