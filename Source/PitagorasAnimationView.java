package upvictoria.pm_mayo_agosto_2025.iti_271421.pi1u2.alonso_cepeda;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RadialGradient;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.DecelerateInterpolator;

public class PitagorasAnimationView extends View {

    private Paint trianglePaint;
    private Paint squareAPaint;
    private Paint squareBPaint;
    private Paint squareHPaint;
    private Paint strokePaint;
    private Paint textPaint;
    private Paint formulaPaint;
    private Paint backgroundPaint;
    private Paint shadowPaint;
    private Paint glowPaint;

    private ValueAnimator animator;
    private float animationProgress = 0f;

    // Puntos del triángulo rectángulo
    private float Ax, Ay; // Vértice del ángulo recto
    private float Bx, By; // Final del cateto horizontal
    private float Cx, Cy; // Final del cateto vertical

    // Medidas
    private float catetoA = 180f; // vertical
    private float catetoB = 240f; // horizontal
    private float hipotenusa;

    // Efectos visuales
    private float pulseScale = 1f;
    private ValueAnimator pulseAnimator;

    public PitagorasAnimationView(Context context) {
        super(context);
        init();
    }

    public PitagorasAnimationView(Context context, AttributeSet attrs) {
        super(context, attrs);
        init();
    }

    private void init() {
        // Calcular hipotenusa
        hipotenusa = (float) Math.sqrt(catetoA * catetoA + catetoB * catetoB);

        initPaints();
        startAnimation();
        startPulseAnimation();
    }

    private void initPaints() {
        // Background con gradiente
        backgroundPaint = new Paint(Paint.ANTI_ALIAS_FLAG);

        // Triángulo con gradiente
        trianglePaint = new Paint(Paint.ANTI_ALIAS_FLAG);
        trianglePaint.setAlpha(200);

        // Cuadrados con gradientes vibrantes
        squareAPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
        squareAPaint.setAlpha(180);

        squareBPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
        squareBPaint.setAlpha(180);

        squareHPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
        squareHPaint.setAlpha(180);

        // Bordes con efecto glow
        strokePaint = new Paint(Paint.ANTI_ALIAS_FLAG);
        strokePaint.setStyle(Paint.Style.STROKE);
        strokePaint.setStrokeWidth(5f);
        strokePaint.setColor(Color.WHITE);

        // Sombras
        shadowPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
        shadowPaint.setColor(Color.parseColor("#40000000"));
        shadowPaint.setStyle(Paint.Style.FILL);

        // Efecto glow
        glowPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
        glowPaint.setStyle(Paint.Style.STROKE);
        glowPaint.setStrokeWidth(8f);
        glowPaint.setColor(Color.parseColor("#80FFFFFF"));

        // Texto moderno
        textPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
        textPaint.setTextSize(50f);
        textPaint.setColor(Color.WHITE);
        textPaint.setTypeface(Typeface.create("sans-serif-medium", Typeface.BOLD));
        textPaint.setTextAlign(Paint.Align.CENTER);
        textPaint.setShadowLayer(4f, 2f, 2f, Color.parseColor("#80000000"));

        // Fórmula con estilo
        formulaPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
        formulaPaint.setTextSize(66f);
        formulaPaint.setColor(Color.parseColor("#FFD700"));
        formulaPaint.setTypeface(Typeface.create("sans-serif", Typeface.BOLD));
        formulaPaint.setTextAlign(Paint.Align.CENTER);
        formulaPaint.setShadowLayer(6f, 3f, 3f, Color.parseColor("#80000000"));
    }

    private void updateGradients(float width, float height) {
        // Background gradient
        LinearGradient bgGradient = new LinearGradient(
                0, 0, 0, height,
                Color.parseColor("#1a1a2e"), Color.parseColor("#16213e"),
                Shader.TileMode.CLAMP
        );
        backgroundPaint.setShader(bgGradient);

        // Triangle gradient
        LinearGradient triangleGradient = new LinearGradient(
                Ax, Ay, Cx, Cy,
                Color.parseColor("#00ff88"), Color.parseColor("#00d4ff"),
                Shader.TileMode.CLAMP
        );
        trianglePaint.setShader(triangleGradient);

        // Square A gradient (rojo-naranja)
        RadialGradient squareAGradient = new RadialGradient(
                Cx - catetoA/2, (Cy + Ay)/2, catetoA/2,
                Color.parseColor("#ff6b6b"), Color.parseColor("#ff4757"),
                Shader.TileMode.CLAMP
        );
        squareAPaint.setShader(squareAGradient);

        // Square B gradient (azul-cian)
        RadialGradient squareBGradient = new RadialGradient(
                (Ax + Bx)/2, Ay + catetoB/2, catetoB/2,
                Color.parseColor("#3742fa"), Color.parseColor("#2f3542"),
                Shader.TileMode.CLAMP
        );
        squareBPaint.setShader(squareBGradient);

        // Square H gradient (morado-rosa)
        float centerX = (Bx + Cx) / 2f;
        float centerY = (By + Cy) / 2f;
        RadialGradient squareHGradient = new RadialGradient(
                centerX, centerY, hipotenusa/2,
                Color.parseColor("#a55eea"), Color.parseColor("#8e44ad"),
                Shader.TileMode.CLAMP
        );
        squareHPaint.setShader(squareHGradient);
    }

    private void calculateTrianglePoints(float centerX, float centerY) {
        // A es el vértice del ángulo recto (abajo-izquierda)
        Ax = centerX - catetoB/2;
        Ay = centerY + catetoA/2;

        // B es el final del cateto horizontal (abajo-derecha)
        Bx = Ax + catetoB;
        By = Ay;

        // C es el final del cateto vertical (arriba-izquierda)
        Cx = Ax;
        Cy = Ay - catetoA;
    }

    private void startAnimation() {
        animator = ValueAnimator.ofFloat(0f, 1f);
        animator.setDuration(8000);
        animator.setInterpolator(new DecelerateInterpolator(1.5f));
        animator.setRepeatCount(ValueAnimator.INFINITE);
        animator.setRepeatMode(ValueAnimator.RESTART);

        animator.addUpdateListener(animation -> {
            animationProgress = (float) animation.getAnimatedValue();
            invalidate();
        });

        animator.start();
    }

    private void startPulseAnimation() {
        pulseAnimator = ValueAnimator.ofFloat(0.95f, 1.05f);
        pulseAnimator.setDuration(2000);
        pulseAnimator.setRepeatCount(ValueAnimator.INFINITE);
        pulseAnimator.setRepeatMode(ValueAnimator.REVERSE);

        pulseAnimator.addUpdateListener(animation -> {
            pulseScale = (float) animation.getAnimatedValue();
        });

        pulseAnimator.start();
    }

    @Override
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);

        float width = getWidth();
        float height = getHeight();

        // Background gradient
        canvas.drawRect(0, 0, width, height, backgroundPaint);

        float centerX = width / 2f;
        float centerY = height / 2f;

        calculateTrianglePoints(centerX, centerY);
        updateGradients(width, height);

        canvas.save();
        canvas.scale(pulseScale, pulseScale, centerX, centerY);

        // Fase 1: Triángulo (0.0 - 0.2)
        if (animationProgress >= 0f) {
            float triangleAlpha = easeInOutCubic(Math.min(1f, animationProgress * 5f));
            drawTriangle(canvas, triangleAlpha);
        }

        // Fase 2: Cuadrado del cateto A (0.2 - 0.4)
        if (animationProgress >= 0.2f) {
            float squareAAlpha = easeInOutCubic(Math.min(1f, (animationProgress - 0.2f) * 5f));
            drawSquareA(canvas, squareAAlpha);
        }

        // Fase 3: Cuadrado del cateto B (0.4 - 0.6)
        if (animationProgress >= 0.4f) {
            float squareBAlpha = easeInOutCubic(Math.min(1f, (animationProgress - 0.4f) * 5f));
            drawSquareB(canvas, squareBAlpha);
        }

        // Fase 4: Cuadrado de la hipotenusa (0.6 - 0.8)
        if (animationProgress >= 0.6f) {
            float squareHAlpha = easeInOutCubic(Math.min(1f, (animationProgress - 0.6f) * 5f));
            drawSquareHipotenusa(canvas, squareHAlpha);
        }

        canvas.restore();

        // Fase 5: Fórmula (0.8 - 1.0)
        if (animationProgress >= 0.8f) {
            float formulaAlpha = easeInOutCubic(Math.min(1f, (animationProgress - 0.8f) * 5f));
            drawFormula(canvas, centerX, centerY - 220, formulaAlpha);
        }
    }

    private float easeInOutCubic(float t) {
        return t < 0.5f ? 4f * t * t * t : 1f - (float) Math.pow(-2f * t + 2f, 3f) / 2f;
    }

    private void drawTriangle(Canvas canvas, float alpha) {
        trianglePaint.setAlpha((int)(200 * alpha));
        strokePaint.setAlpha((int)(255 * alpha));
        glowPaint.setAlpha((int)(128 * alpha));

        Path trianglePath = new Path();
        trianglePath.moveTo(Ax, Ay);
        trianglePath.lineTo(Bx, By);
        trianglePath.lineTo(Cx, Cy);
        trianglePath.close();

        // Sombra
        canvas.save();
        canvas.translate(4, 4);
        shadowPaint.setAlpha((int)(100 * alpha));
        canvas.drawPath(trianglePath, shadowPaint);
        canvas.restore();

        // Glow effect
        canvas.drawPath(trianglePath, glowPaint);

        // Triángulo principal
        canvas.drawPath(trianglePath, trianglePaint);
        canvas.drawPath(trianglePath, strokePaint);

        // Etiquetas con animación
        if (alpha > 0.5f) {
            float textAlpha = (alpha - 0.5f) * 2f;
            textPaint.setAlpha((int)(255 * textAlpha));

            canvas.drawText("a", Ax - 45, (Ay + Cy) / 2 + 12, textPaint);
            canvas.drawText("b", (Ax + Bx) / 2, Ay + 45, textPaint);
            canvas.drawText("c", (Bx + Cx) / 2 + 35, (By + Cy) / 2 - 20, textPaint);
        }
    }

    private void drawSquareA(Canvas canvas, float alpha) {
        drawSquareWithEffects(canvas, alpha, squareAPaint,
                Cx - catetoA, Cy, Cx, Ay, "a²");
    }

    private void drawSquareB(Canvas canvas, float alpha) {
        drawSquareWithEffects(canvas, alpha, squareBPaint,
                Ax, Ay, Bx, Ay + catetoB, "b²");
    }

    private void drawSquareWithEffects(Canvas canvas, float alpha, Paint paint,
                                       float left, float top, float right, float bottom, String label) {
        paint.setAlpha((int)(180 * alpha));
        strokePaint.setAlpha((int)(255 * alpha));
        glowPaint.setAlpha((int)(128 * alpha));

        // Sombra
        canvas.save();
        canvas.translate(6, 6);
        shadowPaint.setAlpha((int)(120 * alpha));
        canvas.drawRect(left, top, right, bottom, shadowPaint);
        canvas.restore();

        // Glow effect
        canvas.drawRect(left, top, right, bottom, glowPaint);

        // Cuadrado principal
        canvas.drawRect(left, top, right, bottom, paint);
        canvas.drawRect(left, top, right, bottom, strokePaint);

        // Etiqueta con entrada suave
        if (alpha > 0.6f) {
            textPaint.setAlpha((int)(255 * (alpha - 0.6f) * 2.5f));
            canvas.drawText(label, (left + right) / 2, (top + bottom) / 2 + 12, textPaint);
        }
    }

    private void drawSquareHipotenusa(Canvas canvas, float alpha) {
        squareHPaint.setAlpha((int)(180 * alpha));
        strokePaint.setAlpha((int)(255 * alpha));
        glowPaint.setAlpha((int)(128 * alpha));

        // Calcular posición y rotación
        float centerX = (Bx + Cx) / 2f;
        float centerY = (By + Cy) / 2f;

        float angle = (float) Math.atan2(Cy - By, Cx - Bx);
        float perpAngle = angle + (float) Math.PI / 2f;
        float offset = hipotenusa / 2f;
        float squareCenterX = centerX + (float) Math.cos(perpAngle) * offset;
        float squareCenterY = centerY + (float) Math.sin(perpAngle) * offset;

        Path squarePath = new Path();
        float halfSize = hipotenusa / 2f;

        float[] localX = {-halfSize, halfSize, halfSize, -halfSize};
        float[] localY = {-halfSize, -halfSize, halfSize, halfSize};

        for (int i = 0; i < 4; i++) {
            float rotatedX = localX[i] * (float) Math.cos(angle) - localY[i] * (float) Math.sin(angle);
            float rotatedY = localX[i] * (float) Math.sin(angle) + localY[i] * (float) Math.cos(angle);

            float finalX = squareCenterX + rotatedX;
            float finalY = squareCenterY + rotatedY;

            if (i == 0) {
                squarePath.moveTo(finalX, finalY);
            } else {
                squarePath.lineTo(finalX, finalY);
            }
        }
        squarePath.close();

        // Sombra
        canvas.save();
        canvas.translate(6, 6);
        shadowPaint.setAlpha((int)(120 * alpha));
        canvas.drawPath(squarePath, shadowPaint);
        canvas.restore();

        // Glow effect
        canvas.drawPath(squarePath, glowPaint);

        // Cuadrado principal
        canvas.drawPath(squarePath, squareHPaint);
        canvas.drawPath(squarePath, strokePaint);

        if (alpha > 0.6f) {
            textPaint.setAlpha((int)(255 * (alpha - 0.6f) * 2.5f));
            canvas.drawText("c²", squareCenterX, squareCenterY + 12, textPaint);
        }
    }

    private void drawFormula(Canvas canvas, float centerX, float centerY, float alpha) {
        formulaPaint.setAlpha((int)(255 * alpha));
        textPaint.setAlpha((int)(255 * alpha));

        float topY = centerY - 490; // Ajusta este valor según qué tan arriba lo quieras


        canvas.drawText("a² + b² = c²", centerX, topY, formulaPaint);

        String valores = String.format("%.0f² + %.0f² = %.0f²", catetoA, catetoB, hipotenusa);
        canvas.drawText(valores, centerX, topY + 45, textPaint);

        String calculo = String.format("%.0f + %.0f = %.0f",
                catetoA * catetoA, catetoB * catetoB, hipotenusa * hipotenusa);
        canvas.drawText(calculo, centerX, topY + 85, textPaint);
    }

    @Override
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (animator != null) {
            animator.cancel();
        }
        if (pulseAnimator != null) {
            pulseAnimator.cancel();
        }
    }

    public void pauseAnimation() {
        if (animator != null && animator.isRunning()) {
            animator.pause();
        }
        if (pulseAnimator != null && pulseAnimator.isRunning()) {
            pulseAnimator.pause();
        }
    }

    public void resumeAnimation() {
        if (animator != null && animator.isPaused()) {
            animator.resume();
        }
        if (pulseAnimator != null && pulseAnimator.isPaused()) {
            pulseAnimator.resume();
        }
    }

    public void restartAnimation() {
        if (animator != null) {
            animator.cancel();
        }
        if (pulseAnimator != null) {
            pulseAnimator.cancel();
        }
        startAnimation();
        startPulseAnimation();
    }
}