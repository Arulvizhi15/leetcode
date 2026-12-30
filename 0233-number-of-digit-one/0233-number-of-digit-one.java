class Solution {
    public int countDigitOne(int n) {
        if(n<=0) return 0;
        if(n<10) return 1;
        int pwr=1, fDigit=0, fCount=0, remainder=0;
        while(n/pwr>=10) pwr*=10;
        fDigit = n/pwr;
        remainder = n%pwr;
        if(fDigit==1) fCount = remainder+1;
        else fCount = pwr;
        return fCount+fDigit*countDigitOne(pwr-1)+countDigitOne(remainder);
    }
}