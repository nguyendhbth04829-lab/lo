package vn.fpoly.demo24.methods;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class MyUtilTest {
MyUtil myUtil = new MyUtil();
    @Test
    void kiemtra() {
  Exception exception= assertThrows(IllegalArgumentException.class,()->myUtil.kiemtra(9.1));
  assertEquals("xuat sac",exception.getMessage());
    }
@Test
    void testgioi(){
    Exception exception= assertThrows(IllegalArgumentException.class,()->myUtil.kiemtra(8.0));
    assertEquals("gioi",exception.getMessage());
}

@Test
    void testkha(){
    Exception exception= assertThrows(IllegalArgumentException.class,()->myUtil.kiemtra(6.));
    assertEquals("trung binh",exception.getMessage());
}
@Test
    void testyeu(){
        Exception exception = assertThrows(IllegalArgumentException.class,()->myUtil.kiemtra(3));
        assertEquals("Yeu",exception.getMessage());
}
}