function func(I I)I
t0 = a gt b
t6 = t0
t7 = not t6
cjump t7 L2
L0:
t1 = a lt b

t3 = t1
t4 = not t3
cjump t4 L1
t2 = a add 1
a = t2


jump L0
L1:
t5 = a sub b
return t5

L2:
t8 = a add b
return t8

end function

function main()V

t9 = a add 2
t10 = neg t9
t11 = 1 mul t10
t12 = 30 add t11
t13 = pos 4
t14 = t12 add t13
t15 = inc t14
b = t15

t16 = a add 2
t17 = neg t16
t18 = 1 mul t17
t19 = 30 add t18
t20 = pos 4
t21 = t19 add t20
t22 = inc t21
t23 = fes add as
t24 = call as(t22, t23)
t25 = neg t24

L9:
t26 = a lt 10
t27 = z lt 15
t28 = m neq 20
t29 = t27 and t28
t30 = not t29
t31 = t26 or t30

t57 = t31
t58 = not t57
cjump t58 L10
L7:
t32 = A lt 10
t33 = Z lt 15
t34 = M neq 20
t35 = t33 and t34
t36 = t32 or t35

t54 = t36
t55 = not t54
cjump t55 L8
t37 = a lt 10
t38 = z lt 15
t39 = m neq 20
t40 = t38 and t39
t41 = t37 or t40
t52 = t41
t53 = not t52
cjump t53 L4
L5:
t42 = inc a
a = t42


jump L6
L4:
t43 = a lt 10
t44 = z lt 15
t45 = m neq 20
t46 = t44 and t45
t47 = t43 or t46
t49 = t47
t50 = not t49
cjump t50 L3
t48 = dec a
a = t48


L3:
t51 = dec a
a = t51


L6:

jump L7
L8:
t56 = inc a


jump L9
L10:

end function

