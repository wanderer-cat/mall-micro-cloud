package com.example.mall.service;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

/**
 * TODO
 *
 * @version 1.0
 * @Author lee
 * @Since 1.0
 * @date 2026/7/10
 */
@SpringBootTest
public class AsecpetServiceTest {
@Autowired
private IAsecptService asecptService;
@Test
    public void testSaveData(){
    asecptService.saveData();}
@Test
    public void testDeleteData(){
    asecptService.deleteData();
}
@Test
     public void testUpdateData() {
    asecptService.updateData();
}
@Test
    public void testQuery() {
    asecptService.query(10,20);
}
}
