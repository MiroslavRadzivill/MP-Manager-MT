package io.github.abdurazaaqmohammed.ui.common.util;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PixelFormat;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/**
 * Original flat Material 2 file-type icons drawn directly on the pane surface
 * (no square background tile): bare folder silhouettes, folded-corner labeled
 * document pages (matching {@link PdfIconDrawable}), and bare media/archive glyphs.
 */
final class ClassicFileIconDrawable extends Drawable {

    enum Kind {
        FOLDER,
        PARENT_FOLDER,
        ARCHIVE,
        PAGE
    }

    private static final int PAPER = 0xFFF5F7FA;
    private static final int PAPER_EDGE = 0xFFCFD8DC;
    private static final int FOLD = 0xFFDFE6EC;
    private static final int LINE_COLOR = 0xFF90A4AE;

    private final Kind kind;
    private final int accent;
    private final int secondary;
    private final @Nullable String badge;
    private final float density;

    private final Paint paint = new Paint(Paint.ANTI_ALIAS_FLAG);
    private final Paint textPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
    private final Path path = new Path();
    private final Path fold = new Path();
    private final RectF rect = new RectF();

    private ClassicFileIconDrawable(Kind kind, int accent, int secondary, @Nullable String badge, float density) {
        this.kind = kind;
        this.accent = accent;
        this.secondary = secondary;
        this.badge = badge;
        this.density = density;
        textPaint.setColor(Color.WHITE);
        textPaint.setTypeface(Typeface.create(Typeface.DEFAULT, Typeface.BOLD));
        textPaint.setTextAlign(Paint.Align.CENTER);
    }

    static ClassicFileIconDrawable folder(int bodyColor, int tabColor, boolean parentUp, float density) {
        return new ClassicFileIconDrawable(parentUp ? Kind.PARENT_FOLDER : Kind.FOLDER, bodyColor, tabColor, null, density);
    }

    static ClassicFileIconDrawable archive(int bodyColor, int stripeColor, float density) {
        return new ClassicFileIconDrawable(Kind.ARCHIVE, bodyColor, stripeColor, null, density);
    }

    static ClassicFileIconDrawable page(int bannerColor, @Nullable String label, float density) {
        return new ClassicFileIconDrawable(Kind.PAGE, bannerColor, 0, label, density);
    }

    @Override
    public void draw(@NonNull Canvas canvas) {
        Rect bounds = getBounds();
        if (bounds.isEmpty()) return;
        float size = Math.min(bounds.width(), bounds.height());
        float left = bounds.left + (bounds.width() - size) / 2f;
        float top = bounds.top + (bounds.height() - size) / 2f;

        canvas.save();
        canvas.translate(left, top);
        float s = size / 48f;

        switch (kind) {
            case FOLDER, PARENT_FOLDER -> drawFolder(canvas, s, kind == Kind.PARENT_FOLDER);
            case ARCHIVE -> drawArchive(canvas, s);
            case PAGE -> drawPage(canvas, s);
        }

        canvas.restore();
    }

    private void drawFolder(Canvas canvas, float s, boolean parentUp) {
        // Back tab
        paint.setStyle(Paint.Style.FILL);
        paint.setColor(secondary);
        path.reset();
        path.moveTo(4f * s, 12f * s);
        path.quadTo(4f * s, 8f * s, 8f * s, 8f * s);
        path.lineTo(18f * s, 8f * s);
        path.lineTo(22.5f * s, 13f * s);
        path.lineTo(40f * s, 13f * s);
        path.quadTo(44f * s, 13f * s, 44f * s, 17f * s);
        path.lineTo(44f * s, 21f * s);
        path.lineTo(4f * s, 21f * s);
        path.close();
        canvas.drawPath(path, paint);

        // Front body
        paint.setColor(accent);
        rect.set(4f * s, 15f * s, 44f * s, 39.5f * s);
        canvas.drawRoundRect(rect, 3.2f * s, 3.2f * s, paint);

        // Subtle crisp top lip highlight
        paint.setColor(0x22FFFFFF);
        rect.set(4.5f * s, 15f * s, 43.5f * s, 16.5f * s);
        canvas.drawRoundRect(rect, 1f * s, 1f * s, paint);

        if (parentUp) {
            paint.setColor(0xEEFFFFFF);
            paint.setStyle(Paint.Style.STROKE);
            paint.setStrokeWidth(3f * s);
            paint.setStrokeCap(Paint.Cap.ROUND);
            paint.setStrokeJoin(Paint.Join.ROUND);
            path.reset();
            path.moveTo(19f * s, 26f * s);
            path.lineTo(24f * s, 21f * s);
            path.lineTo(29f * s, 26f * s);
            path.moveTo(24f * s, 21.5f * s);
            path.lineTo(24f * s, 33f * s);
            canvas.drawPath(path, paint);
            paint.setStyle(Paint.Style.FILL);
        }
    }

    private void drawArchive(Canvas canvas, float s) {
        // Closed archive box / parcel
        paint.setStyle(Paint.Style.FILL);
        paint.setColor(0x28000000);
        rect.set(7f * s, 8.5f * s, 41f * s, 42.5f * s);
        canvas.drawRoundRect(rect, 3.5f * s, 3.5f * s, paint);

        paint.setColor(accent);
        rect.set(7f * s, 7f * s, 41f * s, 41f * s);
        canvas.drawRoundRect(rect, 3.5f * s, 3.5f * s, paint);

        // Top lid tint
        paint.setColor(secondary);
        rect.set(7f * s, 7f * s, 41f * s, 15f * s);
        canvas.drawRoundRect(rect, 3.5f * s, 3.5f * s, paint);
        rect.set(7f * s, 11f * s, 41f * s, 15.5f * s);
        canvas.drawRect(rect, paint);

        // Zipper teeth down the center
        paint.setColor(0xEEFFFFFF);
        float cx = 24f * s;
        for (int i = 0; i < 4; i++) {
            float y = (10f + i * 5f) * s;
            float xLeft = (i % 2 == 0) ? cx - 3.6f * s : cx + 0.2f * s;
            rect.set(xLeft, y, xLeft + 3.4f * s, y + 2.6f * s);
            canvas.drawRect(rect, paint);
        }
        // Pull tab
        rect.set(cx - 3.8f * s, 30.5f * s, cx + 3.8f * s, 37f * s);
        canvas.drawRoundRect(rect, 1.5f * s, 1.5f * s, paint);
        paint.setColor(accent);
        rect.set(cx - 1.6f * s, 33.4f * s, cx + 1.6f * s, 35.4f * s);
        canvas.drawRect(rect, paint);
    }

    private void drawPage(Canvas canvas, float s) {
        float foldSize = 10f * s;
        float radius = 3f * s;
        float padX = 7.5f * s;
        float padY = 5f * s;
        float pageRight = 48f * s - padX;
        float pageBottom = 48f * s - padY;

        path.reset();
        path.moveTo(padX + radius, padY);
        path.lineTo(pageRight - foldSize, padY);
        path.lineTo(pageRight, padY + foldSize);
        path.lineTo(pageRight, pageBottom - radius);
        path.quadTo(pageRight, pageBottom, pageRight - radius, pageBottom);
        path.lineTo(padX + radius, pageBottom);
        path.quadTo(padX, pageBottom, padX, pageBottom - radius);
        path.lineTo(padX, padY + radius);
        path.quadTo(padX, padY, padX + radius, padY);
        path.close();

        // Subtle shadow
        paint.setStyle(Paint.Style.FILL);
        paint.setColor(0x2E000000);
        canvas.save();
        canvas.translate(0f, 1.1f * s);
        canvas.drawPath(path, paint);
        canvas.restore();

        // Paper body
        paint.setColor(PAPER);
        canvas.drawPath(path, paint);

        // Subtle paper lines
        paint.setColor(LINE_COLOR);
        paint.setAlpha(155);
        float lineLeft = padX + 4.5f * s;
        float lineRightShort = padX + 17f * s;
        float lineRightLong = pageRight - 4.5f * s;
        if (badge != null && !badge.isEmpty()) {
            rect.set(lineLeft, padY + 6.5f * s, lineRightShort, padY + 8.6f * s);
            canvas.drawRoundRect(rect, 1f * s, 1f * s, paint);
            rect.set(lineLeft, padY + 12f * s, lineRightLong, padY + 14.1f * s);
            canvas.drawRoundRect(rect, 1f * s, 1f * s, paint);
            rect.set(lineLeft, padY + 17.5f * s, lineRightLong - 3f * s, padY + 19.6f * s);
            canvas.drawRoundRect(rect, 1f * s, 1f * s, paint);
        } else {
            rect.set(lineLeft, padY + 9f * s, lineRightShort, padY + 11.4f * s);
            canvas.drawRoundRect(rect, 1f * s, 1f * s, paint);
            rect.set(lineLeft, padY + 15.5f * s, lineRightLong, padY + 17.9f * s);
            canvas.drawRoundRect(rect, 1f * s, 1f * s, paint);
            rect.set(lineLeft, padY + 22f * s, lineRightLong, padY + 24.4f * s);
            canvas.drawRoundRect(rect, 1f * s, 1f * s, paint);
            rect.set(lineLeft, padY + 28.5f * s, lineRightLong - 6f * s, padY + 30.9f * s);
            canvas.drawRoundRect(rect, 1f * s, 1f * s, paint);
        }
        paint.setAlpha(255);

        // Folded corner flap
        fold.reset();
        fold.moveTo(pageRight - foldSize, padY);
        fold.lineTo(pageRight - foldSize, padY + foldSize - 2f * s);
        fold.quadTo(pageRight - foldSize, padY + foldSize, pageRight - foldSize + 2f * s, padY + foldSize);
        fold.lineTo(pageRight, padY + foldSize);
        fold.close();
        paint.setColor(FOLD);
        canvas.drawPath(fold, paint);

        // Edge stroke
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(0.9f * s);
        paint.setColor(PAPER_EDGE);
        canvas.drawPath(path, paint);
        paint.setStyle(Paint.Style.FILL);

        // Crisp colored format banner across lower portion
        if (badge != null && !badge.isEmpty()) {
            float bLeft = 4f * s;
            float bRight = 44f * s;
            float bTop = 27.5f * s;
            float bBottom = 39.5f * s;
            paint.setColor(accent);
            rect.set(bLeft, bTop, bRight, bBottom);
            canvas.drawRoundRect(rect, 2f * s, 2f * s, paint);

            float textSize = badge.length() <= 3 ? 9.5f * s : 7.8f * s;
            textPaint.setTextSize(textSize);
            Paint.FontMetrics fm = textPaint.getFontMetrics();
            float baseline = (bTop + bBottom) / 2f - (fm.ascent + fm.descent) / 2f;
            canvas.drawText(badge, (bLeft + bRight) / 2f, baseline, textPaint);
        }
    }

    @Override
    public int getIntrinsicWidth() {
        return Math.round(32f * density);
    }

    @Override
    public int getIntrinsicHeight() {
        return Math.round(32f * density);
    }

    @Override
    public void setAlpha(int alpha) {
        paint.setAlpha(alpha);
        textPaint.setAlpha(alpha);
    }

    @Override
    public void setColorFilter(@Nullable ColorFilter colorFilter) {
        paint.setColorFilter(colorFilter);
        textPaint.setColorFilter(colorFilter);
    }

    @Override
    @SuppressWarnings("deprecation")
    public int getOpacity() {
        return PixelFormat.TRANSLUCENT;
    }
}
