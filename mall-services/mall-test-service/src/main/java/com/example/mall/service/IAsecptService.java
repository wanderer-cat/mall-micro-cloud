package com.example.mall.service;

import org.springframework.stereotype.Service;

/**
 * TODO
 *
 * @version 1.0
 * @Author lee
 * @Since 1.0
 * @date 2026/7/10
 */
@Service
public interface IAsecptService {
void saveData();
void updateData();
void deleteData();
int  query(int x,int y);
}
