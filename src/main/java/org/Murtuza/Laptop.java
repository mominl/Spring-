package org.Murtuza;

import org.springframework.aop.scope.ScopedProxyUtils;

class Laptop implements desktop {
    public Laptop(){
        System.out.println("lapotp  constructor");
    }
    public void compile(){
        System.out.println("compiling  in the laptp");
    }
}
