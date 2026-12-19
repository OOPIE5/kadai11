package ex09;
import java.awt.Graphics;

public class LaplacianImageFilter extends AbstractImageFilter {
  // コンストラクタ(引数付きのコンストラクタは継承されないため、明示的に定義する必要がある)
  public LaplacianImageFilter(String name) {
    super(name);
  }

  // 3×3のラプラシアンフィルタ
  private final static int[][] kernel = {
      { 1,  1,  1 },
      { 1, -8,  1 },
      { 1,  1,  1 }
  };

  // 畳み込み演算を行うメソッド
  private int convolution(GrayImage image, int x, int y) {
    int sum = 0;
    for (int ky = -1; ky <= 1; ky++) {
      for (int kx = -1; kx <= 1; kx++) {
        int gray = image.getGray(x + kx, y + ky);
        sum += gray * kernel[ky + 1][kx + 1];
      }
    }
    // 絶対値を取り、0～255に制限して返す
    return Math.min(255, Math.abs(sum));
  }

  @Override
  // 画像にラプラシアンフィルタを適用する
  public void process(GrayImage image) {
    int width = image.getWidth();
    int height = image.getHeight();
    GrayImage copy = new GrayImage(image);
    // 画像の境界を除く各画素に対して畳み込み演算を行う
    for (int y = 1; y < height - 1; y++) {
      for (int x = 1; x < width - 1; x++) {
        // 畳み込み演算を行う
        int gray = convolution(image, x, y);
        // 計算結果をコピー画像に書き込む
        copy.setGray(x, y, gray);
      }
    }
    // 結果を元の画像にコピー
    Graphics g = image.createGraphics();
    g.drawImage(copy, 0, 0, null);
    g.dispose();
  }
}
