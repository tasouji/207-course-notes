/**
 * A def of rectangle with width and height.
 */
public class Rectangle {
  private double width;
  private double height;

  /**
   * Creates a rectangle.
   *
   * @param w width.
   * @param h height.
   */
  public Rectangle(double w, double h) {
    this.width = w;
    this.height = h;
  }

  /**
   * Return the area of shape.
   *
   * @return area.
   */
  public double area() {
    return width * height;
  }

  /**
   * Scales the rectangle by factor.
   *
   * @param factor double.
   */
  public void scale(double factor) {
    width = width * factor;
    height = height * factor;
  }

  /**
   * Checks if rectangle is larger.
   *
   * @param other other rectangle.
   * @return true when larger, false when smaller.
   */
  public boolean isLargerThan(Rectangle other) {
    return area() > other.area();
  }
}