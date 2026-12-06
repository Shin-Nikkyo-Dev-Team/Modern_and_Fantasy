package aaaminecraft.modern_fantasy.libs.gui_framework.component.image;

import aaaminecraft.modern_fantasy.libs.gui_framework.component.MFGuiComponent;
import aaaminecraft.modern_fantasy.libs.gui_framework.layout.MFGuiContext;
import aaaminecraft.modern_fantasy.libs.gui_framework.layout.MFGuiLayout;
import net.minecraft.resources.ResourceLocation;

import java.util.Objects;

/**
 * GUI上にテクスチャ画像を描画するコンポーネント。
 *
 * <p>指定されたテクスチャを、レイアウトで定義された領域に描画する。</p>
 * <p>テクスチャの一部分だけを切り出して描画することもできる。</p>
 */
public class MFGuiImage extends MFGuiComponent {

    /**
     * 描画するテクスチャ
     */
    private ResourceLocation texture;

    /**
     * テクスチャ全体の幅
     */
    private int textureWidth;

    /**
     * テクスチャ全体の高さ。
     */
    private int textureHeight;

    /**
     * 描画元領域のX座標
     */
    private int sourceX;

    /**
     * 描画元領域のY座標
     */
    private int sourceY;

    /**
     * 描画元領域の幅
     */
    private int sourceWidth;

    /**
     * 描画元領域の高さ
     */
    private int sourceHeight;

    public MFGuiImage(
            String id,
            MFGuiLayout layout,
            ResourceLocation texture,
            int textureWidth,
            int textureHeight
    ) {
        this(
                id,
                layout,
                texture,
                textureWidth,
                textureHeight,
                0,
                0,
                textureWidth,
                textureHeight
        );
    }
    /**
     * 画像コンポーネントを生成する。
     *
     * @param id コンポーネントID
     * @param layout レイアウト
     * @param texture テクスチャのリソース位置
     * @param textureWidth テクスチャ全体の幅
     * @param textureHeight テクスチャ全体の高さ
     * @param sourceX 描画元領域のX座標
     * @param sourceY 描画元領域のY座標
     * @param sourceWidth 描画元領域の幅
     * @param sourceHeight 描画元領域の高さ
     */
    public MFGuiImage(
            String id,
            MFGuiLayout layout,
            ResourceLocation texture,
            int textureWidth,
            int textureHeight,
            int sourceX,
            int sourceY,
            int sourceWidth,
            int sourceHeight
    ) {
        super(id, Objects.requireNonNull(layout, "Layout must not be null."));
        this.texture = Objects.requireNonNull(texture, "Texture must not be null.");

        if (textureWidth <= 0 || textureHeight <= 0)
            throw new IllegalArgumentException("Texture dimensions must be positive.");

        if (sourceX < 0 || sourceY < 0
                || sourceWidth <= 0 || sourceHeight <= 0
                || sourceX + sourceWidth > textureWidth
                || sourceY + textureHeight > textureHeight)
            throw new IllegalArgumentException("Source region is outside the texture bounds.");

        this.textureWidth = textureWidth;
        this.textureHeight = textureHeight;
        this.sourceX = sourceX;
        this.sourceY = sourceY;
        this.sourceWidth = sourceWidth;
        this.sourceHeight = sourceHeight;
    }

    /**
     * 画像を描画する。
     *
     * @param context 描画コンテキスト
     */
    @Override
    public void render(MFGuiContext context) {
        Objects.requireNonNull(context, "Context must not be null.");
        if (context.graphics() == null) return;

        MFGuiContext.Bounds parent = context.parentBounds();
        MFGuiLayout.ResolvedLayout bounds = getLayout().resolved(
                parent.x(),
                parent.y(),
                parent.width(),
                parent.height()
        );

        int x = (int) Math.round(bounds.x());
        int y = (int) Math.round(bounds.y());
        int width = (int) Math.round(bounds.width());
        int height = (int) Math.round(bounds.height());

        if (width <= 0 || height <= 0) return;

        context.graphics().blit(
                texture,
                x, y,
                (float) sourceX,
                (float) sourceY,
                width,
                height,
                textureWidth,
                textureHeight
        );
    }

    public ResourceLocation getTexture() {
        return texture;
    }

    public void setTexture(ResourceLocation texture) {
        this.texture = Objects.requireNonNull(texture, "Texture must not be null.");
    }

    public int getTextureWidth() {
        return textureWidth;
    }

    public void setTextureWidth(int textureWidth) {
        this.textureWidth = textureWidth;
    }

    public int getTextureHeight() {
        return textureHeight;
    }

    public void setTextureHeight(int textureHeight) {
        this.textureHeight = textureHeight;
    }

    public int getSourceX() {
        return sourceX;
    }

    public void setSourceX(int sourceX) {
        this.sourceX = sourceX;
    }

    public int getSourceY() {
        return sourceY;
    }

    public void setSourceY(int sourceY) {
        this.sourceY = sourceY;
    }

    public int getSourceWidth() {
        return sourceWidth;
    }

    public void setSourceWidth(int sourceWidth) {
        this.sourceWidth = sourceWidth;
    }

    public int getSourceHeight() {
        return sourceHeight;
    }

    public void setSourceHeight(int sourceHeight) {
        this.sourceHeight = sourceHeight;
    }

    /**
     * 描画元領域を変更する。
     *
     * @param sourceX 描画元X座標
     * @param sourceY 描画元Y座標
     * @param sourceWidth 描画元幅
     * @param sourceHeight 描画元高さ
     */
    public void setSourceRegion(
            int sourceX,
            int sourceY,
            int sourceWidth,
            int sourceHeight
    ) {
        if (sourceX < 0 || sourceY < 0
                || sourceWidth <= 0 || sourceHeight <= 0
                || sourceX + sourceWidth > textureWidth
                || sourceY + sourceHeight > textureHeight)
            throw new IllegalArgumentException("Source region is outside the texture bounds.");

        this.sourceX = sourceX;
        this.sourceY = sourceY;
        this.sourceWidth = sourceWidth;
        this.sourceHeight = sourceHeight;
    }
}
