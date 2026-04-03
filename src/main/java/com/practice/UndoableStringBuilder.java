package com.practice;

import java.util.ArrayDeque;
import java.util.Deque;

public class UndoableStringBuilder {

    private char[] value;
    private int count;
    private final Deque<Snapshot> history;

    //копирование состояния объекта
    private static final class Snapshot {
        private final char[] value;
        private final int count;

        private Snapshot(char[] value, int count) {
            this.value = new char[count];
            System.arraycopy(value, 0, this.value, 0, count);
            this.count = count;
        }
    }

    public UndoableStringBuilder() {
        value = new char[16];
        count = 0;
        history = new ArrayDeque<>();
        saveSnapshot();
    }

    //сохранение снимка в историю
    private void saveSnapshot() {
        history.push(new Snapshot(value, count));
    }

    //за основу взят метод из AbstractStringBuilder адаптирован и добавлен saveSnapshot()
    public UndoableStringBuilder append(String str) {
        saveSnapshot();
        if (str == null) {
            str = "null";
        }
        int len = str.length();
        ensureCapacity(count + len);
        str.getChars(0, len, value, count);
        count += len;
        return this;
    }

    //за основу взят метод из AbstractStringBuilder адаптирован и добавлен saveSnapshot()
    public UndoableStringBuilder delete(int start, int end) {
        saveSnapshot();
        if (start < 0 || end > count || start > end)
            throw new IndexOutOfBoundsException();
        int len = end - start;
        System.arraycopy(value, end, value, start, count - end);
        count -= len;
        return this;
    }

    //за основу взят метод из AbstractStringBuilder адаптирован и добавлен saveSnapshot()
    public UndoableStringBuilder reverse() {
        saveSnapshot();
        for (int i = 0; i < count / 2; i++) {
            char tmp = value[i];
            value[i] = value[count - 1 - i];
            value[count - 1 - i] = tmp;
        }
        return this;
    }

    //метод отменяющий последнее изменение
    public UndoableStringBuilder undo() {
        if (history.isEmpty()) return this;
        Snapshot prev = history.pop();
        if (value.length < prev.count)
            value = new char[prev.count];
        System.arraycopy(prev.value, 0, value, 0, prev.count);
        count = prev.count;
        return this;
    }

    //за основу взят метод из AbstractStringBuilder и адаптирован
    private void ensureCapacity(int need) {
        if (need > value.length) {
            char[] fresh = new char[Math.max(value.length * 2, need)];
            System.arraycopy(value, 0, fresh, 0, count);
            value = fresh;
        }
    }

    @Override
    public String toString() {
        return new String(value, 0, count);
    }
}