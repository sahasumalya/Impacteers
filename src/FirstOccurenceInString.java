class FirstOccurenceInString {
    public int strStr(String haystack, String needle) {
        int lps[] = new int[needle.length()];
        int length = 0;
        int index = 1;
        // bba--
        // 010
        while(index<needle.length()){
            //System.out.println("index="+index);
            if(needle.charAt(index)==needle.charAt(length)){
                length++;
                lps[index] = length;
                index++;
            } else {
                if(length>0){
                    length = lps[length-1];
                    //System.out.println("length="+length);
                } else {
                    index++;
                }
            }
        }

        int strPtr = 0;
        int patPtr = 0;
        while(strPtr < haystack.length()){
            //System.out.println(strPtr);
            if(needle.charAt(patPtr)==haystack.charAt(strPtr)){
                strPtr++;
                patPtr++;

                if(patPtr==needle.length()){
                    return strPtr-patPtr;
                }
            } else {
                if(patPtr>0){
                    patPtr = lps[patPtr-1];
                }
                else {
                    strPtr++;
                }
            }
        }
        return -1;


        /*int d = 26;
        int q = 101;
        int len = needle.length();
        int product = (int)Math.pow(26, len-1);
        int patternHash = 0;
        // a b c --> a*d2 + b*d1 + c*d0
        for(int i=0;i<needle.length();i++){
            patternHash = (patternHash + needle.charAt(i) * Math.pow(d, needle.length()-i-1))%q;
        }
        int stringhash = 0;
        for(int i=0;i<needle.length();i++){
            stringhash = (stringhash + haystack.charAt(i) * Math.pow(d, needle.length()-i-1))%q;
            if(stringhash==patternHash){
                boolean flag = true;
                for(int j=0;j<needle.length();j++){
                    if(needle.charAt(j)!=haystack.charAt(j)){
                        flag = false;
                        break;
                    }
                }
                if(flag){
                    return 0;
                }
            }
        }

        for(int i=1;i<haystack.length;i++){
            stringhash = ((stringhash - (haystack.charAt(i-1) * Math.pow(d, product)))*d + haystack.charAt(i))%q;
            if(stringhash==patternHash){
                boolean flag = true;
                int startingIndex = i-needle.length() + 1;
                for(int j=0;j<needle.length();j++){
                    if(needle.charAt(j)!=haystack.charAt(startingIndex)){
                        flag = false;
                        break;
                    }
                    startingIndex++;
                }
                if(flag){
                    return 0;
                }
            }
        }*/

    }

}
