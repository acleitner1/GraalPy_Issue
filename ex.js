// Testing tagging ability 
// This is purely for dummy purposes as initially, this function had no input data reads 
// ##resC:dummy##
// ##resN:dummy1## 
// ##sec_int_a:dummy2##
// ##reader:dummy##
// ##res1:dummy2##
// ##res:dummy##
// ##obj."property n":dummy1##


function sayHello() {
    console.log('++++++++++++ Hello from javascript file +++++++++++');
    print("hello from javascript babyy"); 
}

function add(a, b) {
    console.log("adding two numbers");
    return a + b;
}

function funcA() {
   //  var sec_int_a = Polyglot.eval("secL", "sDouble(125.45)");
     var sec_int_a = 42; 
     print(sec_int_a); 
    console.log("func a is not happy...."); 
    var resC = 123 + 456 * 789 / 111 - sec_int_a;
    var resN = funcN(sec_int_a, 2);
    var retd = funcD(resC);
    console.log("after1"); 
    var a = 4;

    for (let i = 0; i < 5; i++) {
        a = a + i;
        for (let j = 0; j < 2; j++) {
            resN = resC + a;
        }
    }
    console.log("after 2"); 

    sayHello();

    console.log('resN in funcA is : ' + resN);

    return resC;
}

function funcD(paramD) {

    var res = funcN(paramD, 2);
    var res1 = "Pizza"; 
    console.log('funcD res from N: ' + res);
    console.log('aii'); 
    // Need to inspect how it looks when we do a read of the .xwerlkj form 
    var value1 = "val"; 
    var value2 = 2; 
    var value3 = "property"; 
    const obj = {
        property1: value1, // property name may be an identifier
        2: value2, // or a number
        "property n": value3, // or a string
    };
    // So we expect obj[2] to get mapped to dummy 2 
    // How does this look in variable assignment 
    console.log("pre object 2: " + obj[1]); 
    // okay so this isn't getting caught?
    obj[2] = res1; 
    obj.property1 = res; 
    // This is getting written, as well 
    // So why don't we see the write?? 
    console.log(obj[2]); 
    console.log("post object 2"); 
    var res1 = ""; 
    const a = ["one", "two", "three"]; 
    a[0] = res; 
    a[1] = res1;  

    return res;
}

function funcN(param, n) {
    console.log('funcN: ' + param);
    // Now, we're going to see if we can catch reading in from a file
    // Going to try to explore what happens on file reads and writes 
    var inputFilename = "hello.java";
    var reader = new java.lang.String(Files.readAllBytes(Paths.get("./" + inputFilename)));
    console.log("reader " + reader); 
    // Want to check that purpose can be propogated as well 

    var value1 = "val"; 
    var value2 = 2; 
    var value3 = "property"; 
    const obj2 = {
        p1: value1, 
        p2: value2, 
        p3: value3, 
    }
    obj2[2] = reader; 
    obj2.p1 = reader; 
    var res1 = ""; 
    const a1 = ["one", "two", "three"]; 
    a1[0] = reader; 
    a1[1] = res1;  
    var checkA = a1[0]; 
    var checkO = obj2.p1; 
    console.log(a1); 


    return param * n;
}

function funcM(param, m) {
    console.log('funcM: ' + param);
    return param / m;
}

function poly_2() {

   //  var poly2_secInt = Polyglot.eval("secL", "sInt(222)");
   poly2_secInt = 222; 
    console.log('poly2_secInt: ' + poly2_secInt);
}

function poly_3() {

   //  var poly3_secInt = Polyglot.eval("secL", "sInt(333)");
   var poly3_secInt = 333; 
    console.log('poly3_secInt: ' + poly3_secInt);
}


function sum_1(n) {
    return n;
}


function sum_2(n, m) {
    return n + m;
}

var Files = Java.type('java.nio.file.Files');
var Paths = Java.type('java.nio.file.Paths');

function sum_6(a, b, c, d, e, f) {
   //  var poly3_secInt = Polyglot.eval("secL", "sInt(333)");
   var poly3_secInt = 333; 
    console.log("=======>>> in sum_6 ------>>>");
    s2 = sum_2(a, b) + sum_2(c, d) + sum_2(e, f);
    return s2;
}

sayHello();
console.log("before the exteriors"); 
var retd = funcD(5.0);
console.log("after ret d"); 
var reta = funcA();
var poly = poly_2();
console.log("--- before the double call --"); 
var double_double = funcD(funcA()); 
console.log("okay last last"); 
var ImageIO = Java.type("javax.imageio.ImageIO");

var writers = ImageIO.getImageWritersByFormatName("png");

// MediaKeySystemAccess.name(null); 

console.log(">>>>>>>> at the end of javascript file >>>>>>");