package com.yupi.soulba.service;

import com.yupi.soulba.utils.AlgorithmUtils;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * 算法工具测试类
 */
public class AlgorithmUtilsTest {

    /**
     * TestForTwoString
     */
    @Test
    void testForTwoString() {
        String str1 = "果酱是狗";
        String str2 = "果酱不是狗";
        String str3 = "果酱是鱼不是狗";
        String str4 = "果酱是鱼";
        //1
        int score1 = AlgorithmUtils.minDistanceForTwoString(str1, str2);
        //3
        int score2 = AlgorithmUtils.minDistanceForTwoString(str1, str3);
        //2
        int score3 = AlgorithmUtils.minDistanceForTwoString(str1, str4);
        System.out.println(score1);
        System.out.println(score2);
        System.out.println(score3);
//        int score3 = AlgorithmUtils.minDistance(str2, str3);
    }


    /**
     * TestForTwoTagList
     */
    @Test
    void testForTwoTagList() {
        List<String> tagList1 = Arrays.asList("Java", "大一", "男", "乒乓球");
        List<String> tagList2 = Arrays.asList("Java", "大二", "男", "乒乓球");
        List<String> tagList3 = Arrays.asList("Java", "大二", "女", "乒乓球");
        List<String> tagList4 = Arrays.asList("Java", "大四", "女", "编程");
        List<String> tagList5 = Arrays.asList("Java", "大四", "女", "编程", "羽毛球");
        List<String> tagList6 = Arrays.asList("Python", "大四", "女", "编程", "篮球");
        // score = 1
        int score1 = AlgorithmUtils.minDistanceForTwoTagList(tagList1, tagList2);
        // score = 2
        int score2 = AlgorithmUtils.minDistanceForTwoTagList(tagList1, tagList3);
        // score = 3
        int score3 = AlgorithmUtils.minDistanceForTwoTagList(tagList1, tagList4);
        // score = 4
        int score4 = AlgorithmUtils.minDistanceForTwoTagList(tagList1, tagList5);
        // score = 5
        int score5 = AlgorithmUtils.minDistanceForTwoTagList(tagList1, tagList6);
        System.out.println(score1);
        System.out.println(score2);
        System.out.println(score3);
        System.out.println(score4);
        System.out.println(score5);
    }
}
