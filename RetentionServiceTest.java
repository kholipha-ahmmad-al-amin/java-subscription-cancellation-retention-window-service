public class RetentionServiceTest {
 static void ok(boolean v){if(!v)throw new AssertionError();}
 public static void main(String[] a){var s=new RetentionService();ok(s.open("r1","c1","price"));ok(!s.open("r1","c1","other"));ok(s.resolve("r1","saved"));ok(s.get("r1").status.equals("SAVED"));ok(!s.resolve("missing","lost"));System.out.println("tests-passed");}
}
