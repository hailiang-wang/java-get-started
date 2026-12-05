/*
 * Copyright (C) 2019. Chatopera Inc, <https://www.chatopera.com>. All rights reserved.
 *  This software and related documentation are provided under a license agreement containing
 *  restrictions on use and disclosure and are protected by intellectual property laws.
 *  Except as expressly permitted in your license agreement or allowed by law, you may not use,
 *  copy, reproduce, translate, broadcast, modify, license, transmit, distribute, exhibit, perform,
 *  publish, or display any part, in any form, or by any means. Reverse engineering, disassembly,
 *  or decompilation of this software, unless required by law for interoperability, is prohibited.
 *
 *
 */

package tutorials.exceptionhandling;

/**
 * 课程内容
 * https://liaoxuefeng.com/books/java/exception/java-exception/index.html
 */
public class Sample {

    public Sample() {
    }

    public String run(final String msg) throws SampleRuntimeException {
        if (msg.equalsIgnoreCase("great")) {
            return "Ok";
        } else {
            // throw new SampleException(msg);
            throw new SampleRuntimeException(msg);
        }
    }

    /**
     * 计算斐波那契数列第 n 项（F(0) = 0, F(1) = 1）。
     *
     * @param n 非负整数索引
     * @return 第 n 项斐波那契数
     * @throws IllegalArgumentException 当 n 为负数时抛出
     * @throws ArithmeticException      当结果超出 long 表示范围时抛出
     */
    public long fibonacci(final int n) {
        if (n < 0) {
            throw new IllegalArgumentException("n must be non-negative, got: " + n);
        }
        if (n <= 1) {
            return n;
        }
        long prev = 0;
        long curr = 1;
        for (int i = 2; i <= n; i++) {
            long next = Math.addExact(prev, curr);
            prev = curr;
            curr = next;
        }
        return curr;
    }

    public static void main(String[] args) {

        // 自定义Exception
        Sample s = new Sample();
        // s.run("some error message."); // 发生了异常 SampleException
        s.run("ss"); // 发生了异常 SampleException

        // 使用assert
        try {
            String a = new String("a");
            String b = new String("b");
            // java -ea -classpath "`pwd`" $javaClassCompiled
            assert a.equals(b) : "a should equal to b.";
        } catch (java.lang.AssertionError e) {
            e.printStackTrace();
        }

        // 使用系统的Exception
        // https://docs.oracle.com/en/java/javase/17/docs/api/java.base/java/lang/Exception.html
        // https://docs.oracle.com/en/java/javase/17/docs/api/java.base/java/lang/RuntimeException.html
        if (args.length == 0) {
            throw new IllegalArgumentException("no args?");
        }

        System.out.println("Done");

        // TODO
        // 1. 区分runtime exception and exception
        // 2. 什么时候使用 assert

    }

}
