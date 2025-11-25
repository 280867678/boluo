package com.slzhibo.library.utils.emoji;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

public class EmojiTrie {
    private final Node root = new Node();

    public EmojiTrie(Collection<Emoji> collection) {
        for (Emoji emoji : collection) {
            Node node = this.root;
            char[] charArray = emoji.getUnicode().toCharArray();
            for (char c : charArray) {
                if (!node.hasChild(c)) {
                    node.addChild(c);
                }
                node = node.getChild(c);
            }
            node.setEmoji(emoji);
        }
    }

    public Matches isEmoji(char[] cArr) {
        if (cArr == null) {
            return Matches.POSSIBLY;
        }
        Node node = this.root;
        for (char c : cArr) {
            if (!node.hasChild(c)) {
                return Matches.IMPOSSIBLE;
            }
            node = node.getChild(c);
        }
        return node.isEndOfEmoji() ? Matches.EXACTLY : Matches.POSSIBLY;
    }

    public Emoji getEmoji(String str) {
        Node node = this.root;
        char[] charArray = str.toCharArray();
        for (char c : charArray) {
            if (!node.hasChild(c)) {
                return null;
            }
            node = node.getChild(c);
        }
        return node.getEmoji();
    }

    public enum Matches {
        EXACTLY,
        POSSIBLY,
        IMPOSSIBLE;

        public boolean exactMatch() {
            return this == EXACTLY;
        }

        public boolean impossibleMatch() {
            return this == IMPOSSIBLE;
        }
    }

    /* access modifiers changed from: private */
    public class Node {
        private final Map<Character, Node> children;
        private Emoji emoji;

        private Node() {
            this.children = new HashMap();
        }

        /* access modifiers changed from: private */
        /* access modifiers changed from: public */
        private void setEmoji(Emoji emoji2) {
            this.emoji = emoji2;
        }

        /* access modifiers changed from: private */
        /* access modifiers changed from: public */
        private Emoji getEmoji() {
            return this.emoji;
        }

        /* access modifiers changed from: private */
        /* access modifiers changed from: public */
        private boolean hasChild(char c) {
            return this.children.containsKey(Character.valueOf(c));
        }

        /* access modifiers changed from: private */
        /* access modifiers changed from: public */
        private void addChild(char c) {
            this.children.put(Character.valueOf(c), new Node());
        }

        /* access modifiers changed from: private */
        /* access modifiers changed from: public */
        private Node getChild(char c) {
            return this.children.get(Character.valueOf(c));
        }

        /* access modifiers changed from: private */
        /* access modifiers changed from: public */
        private boolean isEndOfEmoji() {
            return this.emoji != null;
        }
    }
}
