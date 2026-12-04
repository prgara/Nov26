ls
pwd


echo "text" > fileName ------ overwrite the content in a file
echo "text" >> fileName ------ append the content to a file

head -10 fileName ---- show first 10 lines
tail -5 fileName ---- show last 5 lines
tail -f filename --- it shows real time data
home dir --  ~ 
root dir -- /

cat index.html test.java  > combined.txt ----- concatenate 2 files into one

mkdir --- create a new dir
cp file file ---- copy one file to another
cp -r folder folder ---- copy folders
mv -- move/rename

rm --- delete a file
rm -r --- del a folder
rm -rf --- forcefully del a folder

**Exercise**

create a folder linux and create a folder inside named session2  and create a file inside readme.md
edit this file to add some content and save it.
view the content on the console.
append some content to the same file
view the content again
copy the content to a new file and then rename the file
del the file and then del the folder.

Wildcards --- 
* --- matches anything
? --- matches exactly one char

2 types of paths
- Absolute path --- full address from root dir  ----- /home/student/notes.txt
- Relative path --- from current directory ---   src/sideCourse/dec04/readMe.md

wc -- word count 
line   word    byte     filename
1       2        23      backup.txt


grep --- Global regular expression print

| --- chain commands together ---send o/p of 1 commands as input to other

ls -l


-rw-r--r--. 1 ec2-user ec2-user   0 Nov 27 02:31 anything

type      owner       group          other
-           rw-         r--           r--

r -- read 
w -- write
x -- execute
- no permission

chmod
0 -- no permission
1 -- execute only
2 -- write only
4 -- read only
5 -- rx
6 -- rw
7 -- rwx

644


create 3 files : public, private , exceute
set public to owner read & write, group can read, write  only, other can read only
private -- owner --rw, g,o -- rx
execute -- o -rwx, g,o -- r
chnage priavte to read only and try to edit


