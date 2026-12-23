package com.example.smoke;

import net.minecraft.class_332;
import org.joml.Matrix3x2fStack;
import org.lwjgl.glfw.GLFW;

/** Click-GUI: columns of modules, settings open to the right of the column. */
final class Columns {
    private static final String[] TITLES = {"Визуалы", "Предметы", "Мир"};
    private static final int[][] ITEMS = {{9, 10, 2, 4, 5}, {0, 1, 6, 3}, {7, 8}};
    private static final String[] NAMES = {"Сигарета", "Дым", "Цвет экрана", "Звук", "Глюки",
            "Шкалы", "Бутылка", "Тян", "Мир", "Target ESP", "Jump Circles"};
    private static final int COL = 128, PANEL = 428, WHITE = -855310, GREEN = -13648008, GRAY = -7627630;
    private static int open = -1;

    static void render(ClientMenu m, class_332 g, int mouseX, int mouseY) {
        float s = Math.min(1f, Math.min(m.field_22789 / 828f, m.field_22790 / 384f));
        int vw = (int) (m.field_22789 / s), vh = (int) (m.field_22790 / s);
        m.mx = (int) (mouseX / s);
        m.my = (int) (mouseY / s);
        long win = GLFW.glfwGetCurrentContext();
        m.down = GLFW.glfwGetMouseButton(win, 0) == 1;
        boolean right = GLFW.glfwGetMouseButton(win, 1) == 1;
        m.click = m.down && !m.wasL;
        m.rclick = right && !m.wasR;
        m.wasL = m.down;
        m.wasR = right;
        if (!m.down) m.dragging = null;

        int openColumn = -1;
        for (int c = 0; c < ITEMS.length; c++)
            for (int id : ITEMS[c]) if (id == open) openColumn = c;
        int width = COL * ITEMS.length + 8 + (openColumn >= 0 ? PANEL : 0);
        int height = 372;
        int x = (vw - width) / 2, y = (vh - height) / 2;
        m.rotate(win, m.mx, m.my, m.over(x, y, width, height));

        Matrix3x2fStack stack = g.method_51448();
        stack.pushMatrix();
        stack.scale(s, s);
        Ui.density(g, s);
        Ui.window(g, x, y, width, height);
        Ui.box(g, x + 8, y + 8, width - 16, 30f, 12f, 347668442, 12124122, 0);
        Extra.image(g, "leaf", x + 14, y + 11, 24f / 128f, 0, 0, 128, 128, 128, 128);
        Extra.text(g, m.font(), "Нарко VISUALS", x + 44, y + 19, GREEN, false);

        int cx = x + 8, top = y + 44;
        int panelX = 0;
        for (int c = 0; c < ITEMS.length; c++) {
            column(m, g, c, cx, top);
            cx += COL;
            if (c == openColumn) {
                panelX = cx;
                cx += PANEL;
            }
        }
        if (openColumn >= 0 && open >= 0) {
            ClientMenu.selected = open;
            m.settings(g, panelX, top);
            if (open == 0) {
                Ui.card(g, panelX, top + 236, 420f, 26f);
                boolean v = m.check(g, panelX + 12, top + 241, "Сгорает при затяжке", Opts.burn);
                if (v != Opts.burn) Opts.setBurn(v);
            } else if (open == 10) {
                Ui.card(g, panelX, top + 236, 420f, 26f);
                boolean v = m.check(g, panelX + 12, top + 241, "Крутить лепестки", Opts.rotate);
                if (v != Opts.rotate) Opts.setRotate(v);
            }
        }
        Extra.centered(g, m.font(), "ЛКМ - вкл/выкл, ПКМ - настройки", x + width / 2, y + height - 14, GRAY);
        Extra.draw(g, vw, 2 * (y + height - 62 - 221) + 222, m.click);
        stack.popMatrix();
    }

    private static void column(ClientMenu m, class_332 g, int c, int x, int y) {
        int[] items = ITEMS[c];
        Ui.card(g, x, y, COL - 6, 26 + items.length * 22);
        Extra.centered(g, m.font(), TITLES[c], x + (COL - 6) / 2, y + 8, GREEN);
        for (int i = 0; i < items.length; i++) {
            int id = items[i], ry = y + 23 + i * 22;
            boolean toggle = ClientMenu.hasToggle(id);
            if (m.over(x + 3, ry, COL - 12, 20)) {
                if (m.rclick) open = open == id ? -1 : id;
                if (m.click) {
                    if (toggle) ClientMenu.flip(id);
                    else open = open == id ? -1 : id;
                }
            }
            boolean on = toggle && ClientMenu.enabled(id);
            Ui.button(g, x + 4, ry + 1, COL - 14, 19f, on || open == id);
            Extra.text(g, m.font(), NAMES[id], x + 10, ry + 7, on || open == id ? GREEN : WHITE, false);
            if (toggle) Ui.toggle(g, x + COL - 36, ry + 4, on);
            else Extra.text(g, m.font(), ">", x + COL - 20, ry + 7, GRAY, false);
        }
    }
}
