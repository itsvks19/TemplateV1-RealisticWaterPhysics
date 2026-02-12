/** @Author ITsMagic */
public class WaterAlgorithm {
  private static final float TAU = 6.283185f;
  private static final int MAX_ITER = 6;

  // height method should return the same value than shader height method
  // or physics wont work as expected
  public static float height(float wx, float wz, float time) {
    Vector2 uv = vec2(wx, wz);

    Vector2 p = mod(uv * TAU, TAU) - 250.0f;
    Vector2 i = p.copy();
    float c = 1.0f;
    float inten = 0.005f;

    for (int n = 0; n < MAX_ITER; n++) {
      float t = time * (1.0f - (3.5f / (n + 1)));
      i = p + vec2(cos(t - i.x) + sin(t + i.y), sin(t - i.y) + cos(t + i.x));
      c += 1.0f / length(vec2(p.x / (sin(i.x + t) / inten), p.y / (cos(i.y + t) / inten)));
    }
    c /= MAX_ITER;
    if(Float.isNaN(c)) return 0;
    return c;
  }

  private static Vector2 mod(Vector2 v, float m) {
    return vec2(mod(v.x, m), mod(v.y, m));
  }

  private static float mod(float x, float y) {
    float v = x - y * Math.floor(x/y);
    return v;
  } 

  private static float cos(float v) {
    return Math.cosRad(v);
  }

  private static float sin(float v) {
    return Math.sinRad(v);
  }

  private static Vector2 vec2(float x, float y) {
    return new Vector2(x, y);
  }

  private static float length(Vector2 v) {
    return v.length();
  }
}
