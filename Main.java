public class Main {
    public static void main(String[] args) {
                System.out.println(" KIỂM THỬ LỚP POINT2D ");
                Point2D p2D = new Point2D();
                System.out.println("Điểm 2D mặc định: " + p2D);
                Point2D p2D1 = new Point2D(3.5f, 4.5f);
                System.out.println("Điểm 2D tùy chỉnh: " + p2D1);
                float[] xy = p2D1.getXY();
                System.out.println("Mảng XY nhận được: [" + xy[0] + ", " + xy[1] + "]");
                System.out.println(" KIỂM THỬ LỚP POINT3D ");
                Point3D p3D = new Point3D();
                System.out.println("Điểm 3D mặc định: " + p3D);
                Point3D p3D1 = new Point3D(1.5f, 2.5f, 9.0f);
                System.out.println("Điểm 3D tùy chỉnh: " + p3D1);
                p3D1.setXYZ(10.0f, 20.0f, 30.0f);
                System.out.println("Điểm 3D sau khi dùng setXYZ: " + p3D1);
                float[] xyz = p3D1.getXYZ();
                System.out.print("Mảng XYZ nhận được: [");
                for (int i = 0; i < xyz.length; i++) {
                    System.out.print(xyz[i] + (i < xyz.length - 1 ? ", " : ""));
                }
                System.out.println("]");


    }
}