class Solution:
    def secondHighest(self, s: str) -> int:

        largest = -sys.maxsize - 1
        secLarge = -sys.maxsize - 1

        for i in range(len(s)):
            if(ord(s[i]) >= ord('0') and ord(s[i]) <= ord('9')):
                if(int(s[i]) > largest):
                    secLarge = largest
                    largest =int(s[i])
                elif(int(s[i]) > secLarge and int(s[i]) < largest):
                    secLarge = int(s[i])
        
        if(secLarge == -sys.maxsize - 1):
            return -1
        return secLarge
