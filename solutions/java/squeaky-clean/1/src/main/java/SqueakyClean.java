class SqueakyClean {
    static String clean(String identifier) {
        char[] asArray = identifier.toCharArray();
        StringBuilder builder = new StringBuilder();
        for (int i = 0; i<asArray.length;i++){
            if (Character.isWhitespace(asArray[i])) {
                builder.append('_');
            }
            else if (i > 0 && asArray[i-1] =='-') {
                builder.append(Character.toUpperCase(asArray[i]));
            }
            else if (asArray[i] =='4' ||asArray[i] =='3'||asArray[i] =='0'||asArray[i] =='1'||asArray[i] =='7') {
                if (asArray[i] =='4') {
                    builder.append('a');
                }else if (asArray[i] =='3') {
                    builder.append('e');
                }else if (asArray[i] =='0') {
                    builder.append('o');
                }else if (asArray[i] =='1') {
                    builder.append('l');
                }else if (asArray[i] =='7') {
                    builder.append('t');
                }
            }    
            else if (!Character.isLetter(asArray[i])) {
                //skip
            } else {
                builder.append(asArray[i]);
            }
        }
        return builder.toString();
    }
}
